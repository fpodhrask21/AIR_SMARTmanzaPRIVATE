using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Http.HttpResults;
using Microsoft.AspNetCore.Mvc;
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
        public ActionResult<List<ReviewResponseDto>> GetReviews(int mealId)
        {
            var reviews = _reviewService.GetReviewsByMealIdAsync(mealId);
            if (reviews == null)
                return NotFound();

            return Ok(reviews);
        }

        [HttpPost]
        public async Task<ActionResult<ReviewCreateDto>> CreateReview([FromBody] ReviewCreateDto review)
        {
            var result = await _reviewService.CreateReviewAsync(review);

            if (result == null)
                return Conflict("You have already reviewed this meal.");

            return Ok(result);
        }

        [HttpPut("{reviewId}")]
        public async Task<ActionResult<ReviewCreateDto>> UpdateReview(int reviewId, [FromBody] ReviewCreateDto review)
        {
            var result = await _reviewService.UpdateReviewAsync(reviewId, review);

            if (result == null)
                return NotFound("Review not found.");

            return Ok(result);
        }

        [HttpDelete("{idReview}/{idUser}")]
        public async Task<ActionResult> DeleteReview([FromQuery] int mealId, [FromQuery] int userId)
        {
            await _reviewService.DeleteReviewAsync(mealId, userId);
         
            return NoContent();
        }
    }
}
