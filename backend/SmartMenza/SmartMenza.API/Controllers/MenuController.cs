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

        [HttpGet("catalog")]
        public async Task<ActionResult<List<MenuCatalogDto>>> GetAllMenus()
        {
            var menus = await _menuService.GetAllMenusAsync();
            return Ok(menus);
        }
    }
}
