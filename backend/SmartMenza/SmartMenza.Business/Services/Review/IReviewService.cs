using SmartMenza.Business.Models.Review;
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

        Task<ReviewResponseDto> CreateReviewAsync(ReviewCreateDto dto);
        Task<bool> UpdateReviewAsync(int id, ReviewUpdateDto dto);
        Task<bool> DeleteReviewAsync(int id, int userId);

        List<ReviewResponseDto> GetReviewsByMealIdAsync(int id);
    }
}
