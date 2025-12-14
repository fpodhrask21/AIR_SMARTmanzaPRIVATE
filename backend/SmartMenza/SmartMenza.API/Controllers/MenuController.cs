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
        public async Task<ActionResult<List<DailyMenuListDto>>> GetDailyMenus([FromQuery] DateTime date, [FromQuery] string mealType)
        {
            if (string.IsNullOrWhiteSpace(mealType))
            {
                return BadRequest(new { message = "mealType je obavezan (Doručak, Ručak, Večera)." });
            }

            var result = await _menuService.GetDailyMenusAsync(date, mealType);
            return Ok(new SuccessfulResponseBody<DailyMenuListDto>(result));
        }

        [HttpGet("{id:int}")]
        public async Task<ActionResult<MenuDetailsDto>> GetMenuDetails(int menuId)
        {
            var result = await _menuService.GetMenuDetailsAsync(menuId);

            if (result == null)
            {
                return NotFound(new { message = "Meni nije pronađen." });
            }

            return Ok(new SuccessfulResponseBody<MenuDetailsDto>(new List<MenuDetailsDto> { result }));
        }

        [HttpGet("catalog")]
        public async Task<ActionResult<List<MenuCatalogDto>>> GetAllMenus()
        {
            var menus = await _menuService.GetAllMenusAsync();
            return Ok(new SuccessfulResponseBody<MenuCatalogDto>(menus));
        }
        [HttpDelete("{menuId}")]
        public async Task<ActionResult> DeleteMenu(int menuId)
        {
            await _menuService.DeleteMenuAsync(menuId);
            return Ok(new
            {
                success = true,
                message = "Menu deleted"
            });
        }
    }
}
    