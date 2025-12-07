using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Business.Services.Menu;
using SmartMenza.Data;
using SmartMenza.Data.Entities;

namespace SmartMenza.Business.Services
{
    public class MenuService : IMenuService
    {
        private readonly SmartMenzaContext _context;
        private readonly IMapper _mapper;

        public MenuService(SmartMenzaContext context, IMapper mapper)
        {
            _context = context;
            _mapper = mapper;
        }

        public async Task<List<DailyMenuListDto>> GetDailyMenusAsync(DateTime date, string mealType)
        {
            date = date.Date;
            mealType = mealType.Trim();

            var query = _context.DailyMenus
                .Include(dm => dm.Menu)
                    .ThenInclude(m => m.MenuMeals)
                        .ThenInclude(mm => mm.Meal)
                .Where(dm => dm.Date == date && dm.MealType == mealType);

            var dailyMenus = await query
                .OrderBy(dm => dm.MenuId)
                .ToListAsync();

            var result = dailyMenus
                .Select((dm, index) => new DailyMenuListDto
                {
                    Id = dm.MenuId,
                    Date = dm.Date,
                    MealType = dm.MealType,
                    Name = $"Meni {index + 1}",
                    Summary = string.Join(", ",
                        dm.Menu.MenuMeals
                            .OrderBy(mm => mm.Meal.Category)
                            .Select(mm => mm.Meal.Name))
                })
                .ToList();

            return result;
        }


        public async Task<MenuDetailsDto?> GetMenuDetailsAsync(int id)
        {
            var menu = await _context.Menus
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal)
                        .ThenInclude(meal => meal.NutritionalValue)
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal)
                        .ThenInclude(meal => meal.Reviews)
                .FirstOrDefaultAsync(m => m.Id == id);

            if (menu == null)
                return null;

            var dto = new MenuDetailsDto
            {
                Id = menu.Id,
                Date = DateTime.MinValue,
                MealType = string.Empty,
                Name = $"Meni {menu.Id}",
                Meals = menu.MenuMeals
                    .OrderBy(mm => mm.Meal.Category)
                    .Select(mm => _mapper.Map<MealInMenuDto>(mm))
                    .ToList()
            };

            return dto;
        }

    }
}
