using AutoMapper;
using AutoMapper.QueryableExtensions;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Data;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Menu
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
            return await _context.Menus
                .Where(m => m.Date.Date == date.Date && m.MealType == mealType)
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal)
                .ProjectTo<DailyMenuListDto>(_mapper.ConfigurationProvider)
                .ToListAsync();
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

            return _mapper.Map<MenuDetailsDto>(menu);
        }
    }
}
