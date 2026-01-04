using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models;
using SmartMenza.Business.Models.Review;
using SmartMenza.Business.Services;
using SmartMenza.Business.Services.Review;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;
//using entitet = SmartMenza.Data.Entities;

namespace SmartMenza.Business.Services
{
    public class ReviewService : IReviewService
    {
        private readonly IRepository<Data.Entities.Review> _repository;
        private readonly IMapper _mapper;

        public ReviewService(IRepository<Data.Entities.Review> repository, IMapper mapper)
        {
            _repository = repository;
            _mapper = mapper;
        }

        public async Task<ReviewCreateDto> CreateReviewAsync(ReviewCreateDto reviewDto)
        {
            var existingReview = await _repository.GetAll()
                .FirstOrDefaultAsync(r => r.MealId == reviewDto.MealId && r.UserId == reviewDto.UserId);

            if (existingReview != null)
            {
                return null;
            }

            var newReviewEntity = _mapper.Map<Data.Entities.Review>(reviewDto);

            _repository.Add(newReviewEntity);
            await _repository.SaveAsync();

            return _mapper.Map<ReviewCreateDto>(newReviewEntity);
        }

        public async Task<bool> DoesMealExist(int mealId)
        {
            return await _repository.GetAll().AnyAsync(m => m.Id == mealId);
        }

        public async Task<ReviewResponseDto> GetReviewByIdAsync(int id)
        {
            var review = await _repository.GetByIdAsync(id);

            return _mapper.Map<ReviewResponseDto>(review);
        }

        public async Task<List<ReviewResponseDto>> GetReviewsByMealIdAsync(int mealId)
        {
            var reviews = await _repository.GetAll()
                .Where(x => x.MealId == mealId)
                .Include(x => x.User)
                .Include(x => x.Meal)
                .ToListAsync();

            if (reviews.Count == 0)
                return null;

            return _mapper.Map<List<ReviewResponseDto>>(reviews);
        }

        public async Task<ReviewCreateDto> UpdateReviewAsync(int reviewId, ReviewCreateDto reviewDto)
        {
            var existingReview = await _repository.GetAll()
                .FirstOrDefaultAsync(r => r.Id == reviewId);

            if (existingReview == null)
                return null;

            existingReview.Comment = reviewDto.Comment;
            existingReview.Rating = reviewDto.Rating;
            existingReview.Date = DateTime.UtcNow;

            _repository.Update(existingReview);
            await _repository.SaveAsync();

            return _mapper.Map<ReviewCreateDto>(existingReview);
        }

        public async Task DeleteReviewAsync(int mealId, int userId)
        {
            var review = await _repository.GetAll().FirstOrDefaultAsync(r => r.MealId == mealId && r.UserId == userId);
            if (review == null)
            {
                return;
            }
            _repository.Delete(review);
            await _repository.SaveAsync();
        }

        public async Task<double> GetAverageRatingForMealAsync(int mealId)
        {
            var reviews = await _repository.GetAll()
                .Where(r => r.MealId == mealId)
                .ToListAsync();

            if (reviews.Count == 0)
            {
                return 0;
            }

            double averageRating = reviews.Average(r => r.Rating);
            return averageRating;
        }

        public async Task<List<ReviewResponseDto>> GetReviewsByMealIdSortIdAsync(int mealId, int sortId)
        {
            var reviewsQuery = _repository.GetAll()
                .Where(x => x.MealId == mealId)
                .Include(x => x.User)
                .Include(x => x.Meal);

            IQueryable<Data.Entities.Review> sortedQuery = sortId switch
            {
                1 => reviewsQuery.OrderByDescending(r => r.Date),
                2 => reviewsQuery.OrderBy(r => r.Date),
                3 => reviewsQuery.OrderByDescending(r => r.Rating),
                4 => reviewsQuery.OrderBy(r => r.Rating),
                _ => reviewsQuery
            }; //dokumentirati

            var reviews = await sortedQuery.ToListAsync();

            return _mapper.Map<List<ReviewResponseDto>>(reviews);

        }

        public async Task<ReviewResponseDto?> GetMyReviewForMealAsync(int mealId, int userId)
        {
            var review = await _repository.GetAll()
                .Where(r => r.MealId == mealId && r.UserId == userId && !r.IsHidden)
                .Include(r => r.User)
                .Include(r => r.Meal)
                .FirstOrDefaultAsync();

            if (review == null)
                return null;

            return _mapper.Map<ReviewResponseDto>(review);
        }

        public async Task<int> GetReviewsCountForMealAsync(int mealId)
        {
            return await _repository.GetAll()
                .CountAsync(r => r.MealId == mealId && !r.IsHidden);
        }

    }
}
