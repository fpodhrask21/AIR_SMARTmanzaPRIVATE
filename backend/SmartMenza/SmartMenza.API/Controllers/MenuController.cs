using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Business.Models.Review;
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
        public async Task<ActionResult<DailyMenuListDto>> GetDailyMenus(
            [FromQuery] DateTime date,
            [FromQuery] string mealType)
        {
            var dailyMenus = await _menuService.GetDailyMenusAsync(date, mealType);

            if (dailyMenus == null || !dailyMenus.Any())
            {
                return NotFound(new
                {
                    success = false,
                    message = "No daily menus found for given date and meal type."
                });
            }

            return Ok(new SuccessfulResponseBody<DailyMenuListDto>(dailyMenus));
        }

        [HttpGet("catalog")]
        public async Task<ActionResult<MenuCatalogDto>> GetMenuCatalog()
        {
            var menus = await _menuService.GetMenuCatalogAsync();

            if (menus == null || !menus.Any())
            {
                return NotFound(new
                {
                    success = false,
                    message = "Menu catalog is empty."
                });
            }

            return Ok(new SuccessfulResponseBody<MenuCatalogDto>(menus));
        }

        [HttpDelete("{menuId}")]
        public async Task<ActionResult> DeleteMenu(int menuId)
        {
            try
            {
                await _menuService.DeleteMenuAsync(menuId);
                return Ok(new SuccessfulResponseBody<string>("Menu deleted"));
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
    