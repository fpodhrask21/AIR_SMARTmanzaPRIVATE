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

        public async Task<ReviewResponseDto> CreateReviewAsync(ReviewCreateDto review)
        {
            var reviewEntity = _mapper.Map<Data.Entities.Review>(review);
            _repository.Add(reviewEntity);

            await _repository.SaveAsync();

            return _mapper.Map<ReviewResponseDto>(review);
        }

        public Task<bool> DeleteReviewAsync(int id, int userId)
        {
            throw new NotImplementedException();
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
