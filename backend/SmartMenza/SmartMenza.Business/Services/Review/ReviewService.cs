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

        public async Task<ReviewCreateDto> CreateReviewAsync(ReviewCreateDto review)
        {
            var existingReview = await _repository.GetAll()
                .FirstOrDefaultAsync(r => r.MealId == review.MealId && r.UserId == review.UserId);
            if (existingReview != null)
            {
                return null;
            }

            var reviewEntity = _mapper.Map<Data.Entities.Review>(review);
            _repository.Add(reviewEntity);

            await _repository.SaveAsync();

            return _mapper.Map<ReviewCreateDto>(review);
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

        public async Task<ReviewResponseDto> GetReviewByIdAsync(int id)
        {
            var review = await _repository.GetByIdAsync(id);
            return _mapper.Map<ReviewResponseDto>(review);
        }

        public List<ReviewResponseDto> GetReviewsByMealIdAsync(int mealId)
        {
            var reviews = _repository.GetAll();
            reviews = reviews.Where(x => x.MealId == mealId);
            return _mapper.Map<List<ReviewResponseDto>>(reviews);
        }

        public Task<bool> UpdateReviewAsync(int id, ReviewUpdateDto dto)
        {
            throw new NotImplementedException();
        }
    }
}
