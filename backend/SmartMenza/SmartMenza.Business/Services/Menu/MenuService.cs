using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Business.Services.Menu;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services
{
    public class MenuService : IMenuService
    {
        private readonly IRepository<Data.Entities.Menu> _menuRepository;
        private readonly IRepository<DailyMenu> _dailyMenuRepository;
        private readonly IMapper _mapper;

        public MenuService(
            IRepository<Data.Entities.Menu> menuRepository,
            IRepository<DailyMenu> dailyMenuRepository,
            IMapper mapper)
        {
            _menuRepository = menuRepository;
            _dailyMenuRepository = dailyMenuRepository;
            _mapper = mapper;
        }

        public async Task<List<DailyMenuListDto>> GetDailyMenusAsync(DateTime date, string mealType)
        {
            date = date.Date;
            mealType = (mealType ?? string.Empty).Trim();

            var dailyMenus = await _dailyMenuRepository.GetAll()
                .Where(dm => dm.Date == date && dm.MealType == mealType)

                .Include(dm => dm.Menu)
                    .ThenInclude(m => m.MenuMeals)
                        .ThenInclude(mm => mm.Meal)
                            .ThenInclude(meal => meal.NutritionalValue)

                .Include(dm => dm.Menu)
                    .ThenInclude(m => m.MenuMeals)
                        .ThenInclude(mm => mm.Meal)
                            .ThenInclude(meal => meal.Reviews)

                .OrderBy(dm => dm.MenuId)
                .ToListAsync();

            return _mapper.Map<List<DailyMenuListDto>>(dailyMenus);
        }

        public async Task<List<MenuCatalogDto>> GetMenuCatalogAsync()
        {
            var menus = await _menuRepository.GetAll()
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal)
                .OrderBy(m => m.Id)
                .ToListAsync();

            return _mapper.Map<List<MenuCatalogDto>>(menus);
        }

        public async Task DeleteMenuAsync(int id)
        {
            var menu = await _menuRepository
                .GetAll()
                .Include(m => m.DailyMenus)
                .FirstOrDefaultAsync(m => m.Id == id);

            if (menu == null)
            {
                throw new KeyNotFoundException($"Meni s ID {id} ne postoji.");
            }

            if (menu.DailyMenus != null && menu.DailyMenus.Any())
            {
                throw new InvalidOperationException("Ne možete obrisati meni jer se koristi kao dnevni meni.");
            }

            _menuRepository.Delete(menu);
            await _menuRepository.SaveAsync();
        }

        public async Task DeleteDailyMenuAsync(int id)
        {
            var dailyMenu = await _dailyMenuRepository.GetByIdAsync(id);
            if (dailyMenu == null)
            {
                throw new KeyNotFoundException($"Dnevni meni s ID {id} ne postoji.");
            }

            _dailyMenuRepository.Delete(dailyMenu);
            await _dailyMenuRepository.SaveAsync();
        }
    }
}
