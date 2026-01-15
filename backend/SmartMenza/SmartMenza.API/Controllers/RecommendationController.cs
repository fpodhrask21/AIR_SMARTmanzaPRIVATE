using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.Recommendation;
using SmartMenza.Business.Services.Recommendation;

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class RecommendationController : ControllerBase
    {
        private readonly IRecommendationService _service;

        public RecommendationController(IRecommendationService service)
        {
            _service = service;
        }

        // GET api/recommendation/personalized/5?date=2026-01-12&mealType=Ručak
        [HttpGet("personalized/{studentId}")]
        public async Task<ActionResult<List<RecommendedMealDto>>> GetPersonalized(
            int studentId,
            [FromQuery] DateTime? date = null,
            [FromQuery] string? mealType = null)
        {
            var result = await _service.GetPersonalizedRecommendationsAsync(studentId, date, mealType);
            return Ok(result);
        }
    }
}
