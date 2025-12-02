using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models;
using SmartMenza.Business.Services.NutritionalGoal;
using SmartMenza.Data.Entities;

// For more information on enabling Web API for empty projects, visit https://go.microsoft.com/fwlink/?LinkID=397860

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class NutritionalGoalController : ControllerBase
    {
        private readonly INutritionalGoalService _nutritionalGoalService;

        public NutritionalGoalController(INutritionalGoalService nutritionalGoalService)
        {
            _nutritionalGoalService = nutritionalGoalService;
        }

        // GET: api/<NutritionalGoalController>
        [HttpGet]
        public async Task<ActionResult<List<NutritionalGoalDto>>> GetAllNutritionalGoals()
        {
            var nutritionalGoals = await _nutritionalGoalService.GetAllNutritionalGoals();

            if (nutritionalGoals == null)
                return NotFound(new { message = "There are no nutritional goals"});

            return Ok(nutritionalGoals);
        }

        // GET api/<NutritionalGoalController>/5
        [HttpGet("{userId}")]
        public async Task<ActionResult<List<NutritionalGoalDto>>> GetNutritionGoalByUser(int userId)
        {
            var nutritionGoal = await _nutritionalGoalService.GetNutritionalGoalByUserIdAsync(userId);
            
            if (nutritionGoal == null)
                return NotFound(new { message = "There is no nutritional goal for given userId"});

            return Ok(nutritionGoal);
        }

        // POST api/<NutritionalGoalController>
        [HttpPost]
        public async Task<ActionResult<NutritionalGoalDto>> CreateNutritionalGoal([FromBody] NutritionalGoalDto nutritionalGoal)
        {
            var result = await _nutritionalGoalService.CreateNutritionalGoalAsync(nutritionalGoal);

            if (result == null)
                return Conflict(new { message = "Nutritional goal for this user already exists." });

            return Ok(result);
        }

        // PUT api/<NutritionalGoalController>/5
        [HttpPut("{nutritionalGoalId}")]
        public async Task<ActionResult<NutritionalGoalDto>> UpdateNutritionalGoal(int nutritionalGoalId, [FromBody] NutritionalGoalDto nutritionalGoal)
        {
            var result = await _nutritionalGoalService.UpdateNutritionalGoalAsync(nutritionalGoalId, nutritionalGoal);

            if (result == null)
                return NotFound(new { message = "Nutritional goal not found." });

            return Ok(result);
        }

        // DELETE api/<NutritionalGoalController>/5
        [HttpDelete("{userId}")]
        public async Task<ActionResult> DeleteNutritionalGoal(int userId)
        {
            await _nutritionalGoalService.DeleteNutritionalGoalAsync(userId);

            return Ok(new { message = "Nutritional goal successfuly delete."});
        }
    }
}
