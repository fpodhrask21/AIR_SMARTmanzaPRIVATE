using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Business.Services.Menu;

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class MenuController : ControllerBase
    {
        private readonly IMenuService _menuService;

        public MenuController(IMenuService menuService)
        {
            _menuService = menuService;
        }

        [HttpGet("daily")]
        public async Task<ActionResult<SuccessfulResponseBody<DailyMenuListDto>>> GetDailyMenus([FromQuery] DateTime date, [FromQuery] string mealType)
        {
            if (string.IsNullOrWhiteSpace(mealType))
            {
                return BadRequest(new { message = "mealType je obavezan (Doručak, Ručak, Večera)." });
            }

            var result = await _menuService.GetDailyMenusAsync(date, mealType);

            var response = new SuccessfulResponseBody<DailyMenuListDto>(result);
            return Ok(response);
        }

        [HttpGet("{id:int}")]
        public async Task<ActionResult> GetMenuDetails(int id)
        {
            var result = await _menuService.GetMenuDetailsAsync(id);

            if (result == null)
            {
                return NotFound(new { message = "Meni nije pronađen." });
            }

            var response = new SuccessfulResponseBody<MenuDetailsDto>(new List<MenuDetailsDto> { result });
            return Ok(response);
        }

        [HttpGet()]
        public async Task<ActionResult> GetAllMenus()
        {
            var result = await _menuService.GetAllMenusAsync();

            if (result == null)
            {
                return NotFound(new { message = "Nijedan meni nije pronaden." });
            }

            var response = new SuccessfulResponseBody<DailyMenuListDto>(result);
            return Ok(response);
        }
    }
}
