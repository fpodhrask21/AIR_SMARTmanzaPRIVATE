using SmartMenza.Business.Models;
using SmartMenza.Business.Models.Menu;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Meal
{
    public interface IMealService
    {
        Task<MealDto?> GetMealAsync(int mealId, int userId);
        Task<List<MealInMenuDto>> GetMealCatalogAsync();
        Task DeleteMealAsync(int mealId);
    }
}
