using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Business.Services.Review;
using SmartMenza.Data.Generic;
using SmartMenza.Data.Entities;

namespace SmartMenza.Business.Services.Meal
{
    public class MealService : IMealService
    {
        private readonly IRepository<Data.Entities.Meal> _mealRepository;
        private readonly IRepository<Data.Entities.FavoriteMeal> _favoriteMealRepo;
        private readonly IReviewService _reviewService;
        private readonly IMapper _mapper;

        public MealService(
            IRepository<Data.Entities.Meal> mealRepository,
            IRepository<Data.Entities.FavoriteMeal> favoriteMealRepo,
            IReviewService reviewService,
            IMapper mapper)
        {
            _mealRepository = mealRepository;
            _favoriteMealRepo = favoriteMealRepo;
            _reviewService = reviewService;
            _mapper = mapper;
        }

        public async Task<MealDto?> GetMealAsync(int mealId, int userId)
        {
            var meal = await _mealRepository
                .GetAll()
                .Include(m => m.NutritionalValue)
                .Include(m => m.Reviews)
                .FirstOrDefaultAsync(m => m.Id == mealId);

            if (meal == null)
                return null;

            var dto = _mapper.Map<MealDto>(meal);

            if (userId > 0)
            {
                dto.MyReview = await _reviewService.GetMyReviewForMealAsync(mealId, userId);
                dto.IsFavorite = await _favoriteMealRepo.GetAll()
                    .AnyAsync(f => f.UserId == userId && f.MealId == mealId);
            }
            return dto;
        }

        public async Task<List<MealInMenuDto>> GetMealCatalogAsync()
        {
            var meals = await _mealRepository
                .GetAll()
                .Include(m => m.NutritionalValue)
                .Include(m => m.Reviews)
                .OrderBy(m => m.Id)
                .ToListAsync();

            return _mapper.Map<List<MealInMenuDto>>(meals);
        }

        public async Task DeleteMealAsync(int mealId)
        {
            var meal = await _mealRepository
                .GetAll()
                .Include(m => m.MenuMeals)
                .FirstOrDefaultAsync(m => m.Id == mealId);

            if (meal == null)
            {
                throw new KeyNotFoundException($"Jelo s ID {mealId} ne postoji");
            }

            if (meal.MenuMeals != null && meal.MenuMeals.Any())
            {
                throw new InvalidOperationException("Jelo se ne može izbrisati jer je dio jednog ili više menija.");
            }

            _mealRepository.Delete(meal);
            await _mealRepository.SaveAsync();
        }


    }
}
