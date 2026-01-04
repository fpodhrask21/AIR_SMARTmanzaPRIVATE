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
        Task<List<MenuCatalogDto>> GetMenuCatalogAsync();
        Task DeleteMenuAsync(int menuId);
        Task DeleteDailyMenuAsync(int mealId);
    }
}
