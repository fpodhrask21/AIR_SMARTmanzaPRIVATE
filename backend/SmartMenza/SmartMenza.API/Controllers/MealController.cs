using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Business.Services.Meal;

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class MealController : ControllerBase
    {
        private readonly IMealService _mealService;
        public MealController(IMealService mealService)
        {
            _mealService = mealService;
        }

        [HttpGet("{mealId}")]
        public async Task<ActionResult> GetMeal(int mealId, [FromQuery] int? userId = null)
        {
            var meal = await _mealService.GetMealAsync(mealId, userId ?? 0);
            if (meal == null) return NotFound();
            return Ok(new SuccessfulResponseBody<MealDto>(meal));
        }

        [HttpGet("catalog")]
        public async Task<ActionResult<MealInMenuDto>> GetMealCatalog()
        {
            var meals = await _mealService.GetMealCatalogAsync();

            if (meals == null || !meals.Any())
            {
                return NotFound(new
                {
                    success = false,
                    message = "Nema nijednog jela."
                });
            }

            return Ok(new SuccessfulResponseBody<MealInMenuDto>(meals));
        }

        [HttpDelete("{mealId}")]
        public async Task<ActionResult> DeleteMeal(int mealId)
        {
            try
            {
                await _mealService.DeleteMealAsync(mealId);
                return Ok(new SuccessfulResponseBody<string>("Jelo je uspješno obrisan."));
            }
            catch (KeyNotFoundException ex)
            {
                return NotFound(new
                {
                    success = false,
                    message = ex.Message
                });
            }
            catch (InvalidOperationException ex)
            {
                return Conflict(new
                {
                    success = false,
                    message = ex.Message
                });
            }
        }
    }
}
