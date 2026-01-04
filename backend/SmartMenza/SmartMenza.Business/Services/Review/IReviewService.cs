using SmartMenza.Business.Models.Review;
using SmartMenza.Data.Entities;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Review
{
    public interface IReviewService
    {
        Task<ReviewResponseDto> GetReviewByIdAsync(int id);

        Task<ReviewCreateDto> CreateReviewAsync(ReviewCreateDto dto);

        Task<bool> DoesMealExist(int mealId);

        Task<ReviewCreateDto> UpdateReviewAsync(int reviewId, ReviewCreateDto dto);

        Task DeleteReviewAsync(int mealId, int userId);

        Task<List<ReviewResponseDto>> GetReviewsByMealIdAsync(int id);

        Task<double> GetAverageRatingForMealAsync(int mealId);

        Task<List<ReviewResponseDto>> GetReviewsByMealIdSortIdAsync(int mealId, int sortId);

        Task<ReviewResponseDto?> GetMyReviewForMealAsync(int mealId, int userId);

        Task<int> GetReviewsCountForMealAsync(int mealId);
    }
}
