using Microsoft.AspNetCore.Http;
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

        [HttpGet("{id}")]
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
            await _reviewService.CreateReviewAsync(review);
            return Ok(review);
        }
    }
}
