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
            mealType = mealType.Trim();

            var dailyMenus = await _dailyMenuRepository
                .GetAll()
                .Include(dm => dm.Menu)
                    .ThenInclude(m => m.MenuMeals)
                        .ThenInclude(mm => mm.Meal)
                .Where(dm => dm.Date == date && dm.MealType == mealType)
                .OrderBy(dm => dm.MenuId)
                .ToListAsync();

            var result = new List<DailyMenuListDto>();

            for (int i = 0; i < dailyMenus.Count; i++)
            {
                var dm = dailyMenus[i];

                var dto = new DailyMenuListDto
                {
                    MenuId = dm.MenuId,
                    Date = dm.Date,
                    MealType = dm.MealType,
                    Name = $"Meni {i + 1}",
                    Summary = string.Join(", ",
                        dm.Menu.MenuMeals
                            .OrderBy(mm => mm.Meal.Category)
                            .Select(mm => mm.Meal.Name))
                };

                result.Add(dto);
            }

            return result;
        }

        public async Task<MenuDetailsDto?> GetMenuDetailsAsync(int id)
        {
            var menu = await _menuRepository
                .GetAll()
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
                Name = $"Meni {menu.Id}",
                Meals = menu.MenuMeals
                    .OrderBy(mm => mm.Meal.Category)
                    .Select(mm => _mapper.Map<MealInMenuDto>(mm))
                    .ToList()
            };

            return dto;
        }

        public async Task<List<MenuCatalogDto>> GetAllMenusAsync()
        {
            var menus = await _menuRepository
                .GetAll()
                .Include(m => m.MenuMeals)
                    .ThenInclude(mm => mm.Meal)
                .ToListAsync();

            var result = menus.Select(m => new MenuCatalogDto
            {
                MenuId = m.Id,
                Summary = string.Join(", ",
                    m.MenuMeals
                        .OrderBy(mm => mm.Meal.Category)
                        .Select(mm => mm.Meal.Name))
            }).ToList();

            return result;
        }

        public async Task DeleteMenuAsync(int id)
        {
            var menu = await _menuRepository
                .GetAll()
                .Include(m => m.DailyMenus)
                .FirstOrDefaultAsync(m => m.Id == id);

            if (menu == null)
            {
                throw new KeyNotFoundException($"Menu with ID {id} not found.");
            }

            if (menu.DailyMenus != null && menu.DailyMenus.Any())
            {
                throw new InvalidOperationException(
                    "Cannot delete menu because it is currently used in one or more daily menus.");
            }

            _menuRepository.Delete(menu);
            await _menuRepository.SaveAsync();
        }
    }
}
