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
        private readonly IRepository<DailyMenu> _dailyMenuRepo;
        private readonly IRepository<ReviewEntity> _reviewRepo;

        public RecommendationService(
            IRepository<NutritionGoal> goalRepo,
            IRepository<DailyMenu> dailyMenuRepo,
            IRepository<ReviewEntity> reviewRepo)
        {
            _goalRepo = goalRepo;
            _dailyMenuRepo = dailyMenuRepo;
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
                .FirstOrDefaultAsync(g => g.UserId == studentId);

            // 2) Dostupna jela iz dnevnog menija (sa nutri vrijednostima i review-ima)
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

            // 3) Ako korisnik nema cilj -> fallback: global popularnost
            if (goal == null)
            {
                return meals
                    .OrderByDescending(m => CalculateGlobalPopularityScore(m))
                    .Take(5)
                    .Select(m => new RecommendedMealDto
                    {
                        Name = m.Name,
                        Calories = (int)Math.Round(m.NutritionalValue?.Calories ?? 0),
                        Protein = (int)Math.Round(m.NutritionalValue?.Protein ?? 0),
                        GoalMatchPercentage = 0
                    })
                    .ToList();
            }

            // 4) Preferencije korisnika iz review-a (collaborative-ish signal)
            var mealIds = meals.Select(m => m.Id).ToList();

            var userReviews = await _reviewRepo.GetAll()
                .Where(r => r.UserId == studentId && mealIds.Contains(r.MealId))
                .ToListAsync();

            // 5) Scoring + ranking
            var ranked = meals.Select(meal =>
            {
                var calories = (int)Math.Round(meal.NutritionalValue?.Calories ?? 0);
                var protein = (int)Math.Round(meal.NutritionalValue?.Protein ?? 0);
                var fat = (int)Math.Round(meal.NutritionalValue?.Fat ?? 0);

                var goalScore = CalculateGoalScore(calories, protein, fat, goal);        // 0..100
                var userPrefScore = CalculateUserPreferenceScore(meal.Id, userReviews); // 0..100
                var globalScore = CalculateGlobalPopularityScore(meal);                  // 0..100

                // Weighted scoring (cilj najvažniji, onda user prefs, pa global)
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
                GoalMatchPercentage = x.GoalScore
            })
            .ToList();

            return ranked;
        }

        private static int CalculateGoalScore(int calories, int protein, int fat, NutritionGoal goal)
        {
            // Koliko jedno jelo “pokrije” dnevni cilj (simple ali radi)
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

        private static int CalculateUserPreferenceScore(int mealId, List<ReviewEntity> userReviews)
        {
            // Ako je user već ocijenio jelo: 1..5 -> 0..100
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
