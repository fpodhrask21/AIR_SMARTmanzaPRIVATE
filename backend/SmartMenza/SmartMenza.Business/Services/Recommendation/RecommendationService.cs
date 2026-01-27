using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Recommendation;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;
using MealEntity = SmartMenza.Data.Entities.Meal;
using ReviewEntity = SmartMenza.Data.Entities.Review;

namespace SmartMenza.Business.Services.Recommendation
{
    public class RecommendationService : IRecommendationService
    {
        private readonly IRepository<NutritionGoal> _goalRepo;
        private readonly IRepository<FavoriteMeal> _favoriteMealRepo;
        private readonly IRepository<DailyMenu> _dailyMenuRepo;
        private readonly IRepository<ReviewEntity> _reviewRepo;

        public RecommendationService(
            IRepository<NutritionGoal> goalRepo,
            IRepository<FavoriteMeal> favoriteMealRepo,
            IRepository<DailyMenu> dailyMenuRepo,
            IRepository<ReviewEntity> reviewRepo)
        {
            _goalRepo = goalRepo;
            _dailyMenuRepo = dailyMenuRepo;
            _favoriteMealRepo = favoriteMealRepo;
            _reviewRepo = reviewRepo;
        }

        public async Task<List<RecommendedMealDto>> GetPersonalizedRecommendationsAsync(
            int studentId,
            DateTime? date = null,
            string? mealType = null)
        {
            var targetDate = (date ?? DateTime.UtcNow.Date).Date;
            var targetMealType = string.IsNullOrWhiteSpace(mealType) ? "Ručak" : mealType.Trim();

            // 1) Ciljevi korisnika
            var goal = await _goalRepo.GetAll()
                .AsNoTracking()
                .FirstOrDefaultAsync(g => g.UserId == studentId);

            // 2) Dostupna jela iz dnevnog menija (nutri vrijednosti + reviews)
            var dailyMenus = await _dailyMenuRepo.GetAll()
                .Where(dm => dm.Date == targetDate && dm.MealType == targetMealType)
                .Include(dm => dm.Menu)
                    .ThenInclude(m => m.MenuMeals)
                        .ThenInclude(mm => mm.Meal)
                            .ThenInclude(meal => meal.NutritionalValue)
                .Include(dm => dm.Menu)
                    .ThenInclude(m => m.MenuMeals)
                        .ThenInclude(mm => mm.Meal)
                            .ThenInclude(meal => meal.Reviews)
                .ToListAsync();

            var meals = dailyMenus
                .SelectMany(dm => dm.Menu.MenuMeals.Select(mm => mm.Meal))
                .GroupBy(m => m.Id)
                .Select(g => g.First())
                .ToList();

            if (meals.Count == 0)
                return new List<RecommendedMealDto>();

            var mealIds = meals.Select(m => m.Id).ToList();

            // 3) Preferencije korisnika: favorites + review rating (0..100)
            var favorites = await _favoriteMealRepo.GetAll()
                .AsNoTracking()
                .Where(f => f.UserId == studentId && mealIds.Contains(f.MealId))
                .ToListAsync();

            var userReviews = await _reviewRepo.GetAll()
                .AsNoTracking()
                .Where(r => r.UserId == studentId && mealIds.Contains(r.MealId))
                .ToListAsync();

            // 4) Ako korisnik nema cilj -> fallback: global popularnost + preference info (Task #451 + #186 + #184)
            if (goal == null)
            {
                return meals
                    .OrderByDescending(m => CalculateGlobalPopularityScore(m))
                    .Take(5)
                    .Select(m =>
                    {
                        var pref = CalculateUserPreferenceScore(m.Id, userReviews, favorites);

                        return new RecommendedMealDto
                        {
                            Name = m.Name,
                            Calories = (int)Math.Round(m.NutritionalValue?.Calories ?? 0),
                            Protein = Math.Round(m.NutritionalValue?.Protein ?? 0, 2),
                            GoalMatchPercentage = 0,

                            // Task #451
                            HasGoal = false,

                            // Task #184/#186
                            PreferenceScore = pref,
                            LearnedFromPreferences = pref > 0
                        };
                    })
                    .ToList();
            }

            // 5) Scoring + ranking (goal najvažniji, onda prefs, pa global)
            var ranked = meals
                .Select(meal =>
                {
                    var calories = (int)Math.Round(meal.NutritionalValue?.Calories ?? 0);
                    var protein = Math.Round(meal.NutritionalValue?.Protein ?? 0, 2);
                    var fat = (int)Math.Round(meal.NutritionalValue?.Fat ?? 0);

                    var goalScore = CalculateGoalScore(calories, (int)Math.Round(protein), fat, goal); // 0..100
                    var userPrefScore = CalculateUserPreferenceScore(meal.Id, userReviews, favorites);  // 0..100
                    var globalScore = CalculateGlobalPopularityScore(meal);                             // 0..100

                    var finalScore =
                        0.6 * goalScore +
                        0.3 * userPrefScore +
                        0.1 * globalScore;

                    return new
                    {
                        Meal = meal,
                        Calories = calories,
                        Protein = protein,
                        GoalScore = goalScore,
                        UserPrefScore = userPrefScore,
                        FinalScore = finalScore
                    };
                })
                .OrderByDescending(x => x.FinalScore)
                .Take(5)
                .Select(x => new RecommendedMealDto
                {
                    Name = x.Meal.Name,
                    Calories = x.Calories,
                    Protein = x.Protein,
                    GoalMatchPercentage = x.GoalScore,

                    // Task #451
                    HasGoal = true,

                    // Task #184/#186
                    PreferenceScore = x.UserPrefScore,
                    LearnedFromPreferences = x.UserPrefScore > 0
                })
                .ToList();

            return ranked;
        }

        private static int CalculateGoalScore(int calories, int protein, int fat, NutritionGoal goal)
        {
            // Koliko jedno jelo “pokrije” dnevni cilj
            var c = Percentage(calories, goal.DailyCalories);
            var p = Percentage(protein, goal.DailyProtein);
            var f = Percentage(fat, goal.DailyFat);

            var avg = (c + p + f) / 3.0;
            return (int)Math.Round(avg);
        }

        private static double Percentage(double value, double target)
        {
            if (target <= 0) return 0;
            var pct = (value / target) * 100.0;
            return Math.Clamp(pct, 0, 100);
        }

        /// <summary>
        /// Task #184: Preference score iz FavoriteMeals (hard=100) + rating-a (1..5 -> 0..100).
        /// Task #186: LearnedFromPreferences = score > 0 (računa se gore).
        /// </summary>
        private static int CalculateUserPreferenceScore(
            int mealId,
            List<ReviewEntity> userReviews,
            List<FavoriteMeal> favorites)
        {
            if (favorites.Any(f => f.MealId == mealId))
                return 100;

            var r = userReviews.FirstOrDefault(x => x.MealId == mealId);
            if (r == null) return 0;

            var score = (r.Rating / 5.0) * 100.0;
            return (int)Math.Round(Math.Clamp(score, 0, 100));
        }

        private static int CalculateGlobalPopularityScore(MealEntity meal)
        {
            // Prosječna ocjena svih korisnika: 1..5 -> 0..100
            if (meal.Reviews == null || meal.Reviews.Count == 0)
                return 0;

            var avg = meal.Reviews.Average(r => r.Rating);
            var score = (avg / 5.0) * 100.0;
            return (int)Math.Round(Math.Clamp(score, 0, 100));
        }
    }
}
