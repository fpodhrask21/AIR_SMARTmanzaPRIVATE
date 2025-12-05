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

        private readonly Dictionary<string, int> _mealOrder = new()
        {
            { "Predjelo",    1 },
            { "Glavno jelo", 2 },
            { "Salata",      3 },
            { "Desert",      4 },
            { "Prilog",      5 }
        };

        public MenuService(SmartMenzaContext context, IMapper mapper)
        {
            _context = context;
            _mapper = mapper;
        }

        public async Task<List<DailyMenuListDto>> GetDailyMenusAsync(DateTime date, string mealType)
        {
            var menus = await _context.Menus
                .Where(m => m.Date.Date == date.Date && m.MealType == mealType)
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal)
                .OrderBy(m => m.Id)
                .ToListAsync();

            var dtoList = _mapper.Map<List<DailyMenuListDto>>(menus);

            for (int i = 0; i < dtoList.Count; i++)
            {
                dtoList[i].Name = $"Meni {i + 1}";
            }

            return dtoList;
        }

        public async Task<MenuDetailsDto?> GetMenuDetailsAsync(int menuId)
        {
            var menu = await _context.Menus
                .Where(m => m.Id == menuId)
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal)
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal.NutritionalValue)
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal.Reviews)
                .FirstOrDefaultAsync();

            if (menu == null)
                return null;

            var menusSameDayAndMeal = await _context.Menus
                .Where(m => m.Date.Date == menu.Date.Date && m.MealType == menu.MealType)
                .OrderBy(m => m.Id)
                .Select(m => m.Id)
                .ToListAsync();

            var index = menusSameDayAndMeal.IndexOf(menu.Id);
            var displayNumber = index >= 0 ? index + 1 : 0;

            var dto = _mapper.Map<MenuDetailsDto>(menu);

            if (displayNumber > 0)
            {
                dto.Name = $"Meni {displayNumber}";
            }
            else
            {
                dto.Name = "Meni";
            }

            dto.Meals = dto.Meals
                .OrderBy(m =>
                    _mealOrder.TryGetValue(m.Category, out var order)
                        ? order
                        : 99)
                .ThenBy(m => m.Name)
                .ToList();

            return dto;
        }
        public async Task<List<DailyMenuListDto>> GetAllMenusAsync()
        {
            var menus = await _context.Menus
                .OrderBy(m => m.Id)
                .ToListAsync();

            var dtoList = _mapper.Map<List<DailyMenuListDto>>(menus);

            return dtoList;
        }

    }
}
