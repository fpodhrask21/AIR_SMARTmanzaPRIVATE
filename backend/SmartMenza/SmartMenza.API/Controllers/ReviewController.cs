using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Business.Models.Review;
using SmartMenza.Business.Services.Review;

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class ReviewController : ControllerBase
    {
        private readonly IReviewService _reviewService;

        public ReviewController(IReviewService reviewService)
        {
            _reviewService = reviewService;
        }

        [HttpGet("{mealId}")]
        public async Task<ActionResult<List<ReviewResponseDto>>> GetReviews(int mealId)
        {
            var reviews = await _reviewService.GetReviewsByMealIdAsync(mealId);

            if (reviews == null)
                return NotFound(new { message = "There are no meal reviews for given mealId"});

            return Ok(new SuccessfulResponseBody<ReviewResponseDto>(reviews));
        }

        [HttpPost]
        public async Task<ActionResult<ReviewCreateDto>> CreateReview([FromBody] ReviewCreateDto review)
        {
            if (!await _reviewService.DoesMealExist(review.MealId))
                return NotFound(new { message = "Meal does not exist" });

            var result = await _reviewService.CreateReviewAsync(review);

            if (result == null)
                return Conflict(new { message = "You have already reviewed this meal." });

            return Ok(result);
        }

        [HttpPut("{reviewId}")]
        public async Task<ActionResult<ReviewCreateDto>> UpdateReview(int reviewId, [FromBody] ReviewCreateDto review)
        {
            var result = await _reviewService.UpdateReviewAsync(reviewId, review);

            if (result == null)
                return NotFound(new { message = "Review not found." });

            return Ok(new SuccessfulResponseBody<ReviewCreateDto>(result));
        }

        [HttpDelete("{mealId}/{userId}")]
        public async Task<ActionResult> DeleteReview(int mealId, int userId)
        {
            await _reviewService.DeleteReviewAsync(mealId, userId);

            return Ok(new
            {
                success = true,
                message = "Review deleted"
            });
        }

        [HttpGet("{mealId}/average-rating")]
        public async Task<ActionResult<double>> GetAverageRating(int mealId)
        {
            var averageRating = await _reviewService.GetAverageRatingForMealAsync(mealId);
            return Ok(new SuccessfulResponseBody<double>(averageRating));
        }

        [HttpGet("{mealId}/sorted/{sortId}")]
        public async Task<ActionResult<List<ReviewResponseDto>>> GetSortedReviews(int mealId, int sortId)
        {
            var reviews = await _reviewService.GetReviewsByMealIdSortIdAsync(mealId, sortId);

            if (reviews == null)
                return NotFound(new { message = "There are no meal reviews for given mealId"});



            return Ok(new SuccessfulResponseBody<ReviewResponseDto>(reviews));

        }
    }
}
