using SmartMenza.Business.Models.Menu;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Menu
{
    public interface IMenuService
    {
        Task<List<DailyMenuListDto>> GetDailyMenusAsync(DateTime date, string mealType);
        Task<MenuDetailsDto?> GetMenuDetailsAsync(int menuId);
        Task<List<MenuCatalogDto>> GetAllMenusAsync();
        Task DeleteMenuAsync(int menuId);
    }
}
