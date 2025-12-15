using AutoMapper;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Data.Entities;
using System;
using System.Linq;

namespace SmartMenza.Business.Profiles
{
    public class MenuProfile : Profile
    {
        public MenuProfile()
        {
            CreateMap<MenuMeal, MealInMenuDto>()
                .ForMember(d => d.Id, o => o.MapFrom(s => s.Meal.Id))
                .ForMember(d => d.Name, o => o.MapFrom(s => s.Meal.Name))
                .ForMember(d => d.ImageUrl, o => o.MapFrom(s => s.Meal.ImageUrl))
                .ForMember(d => d.Category, o => o.MapFrom(s => s.Meal.Category))
                .ForMember(d => d.Calories, o => o.MapFrom(s => s.Meal.NutritionalValue != null ? s.Meal.NutritionalValue.Calories : 0))
                .ForMember(d => d.Proteins, o => o.MapFrom(s => s.Meal.NutritionalValue != null ? s.Meal.NutritionalValue.Protein : 0))
                .ForMember(d => d.AverageRating, o => o.MapFrom(s => s.Meal.Reviews.Any() ? Math.Round(s.Meal.Reviews.Average(r => r.Rating), 1) : 0))
                .ForMember(d => d.ReviewCount, o => o.MapFrom(s => s.Meal.Reviews.Count));

            CreateMap<MenuMeal, MealInMenuLiteDto>()
                .ForMember(d => d.Id, o => o.MapFrom(s => s.Meal.Id))
                .ForMember(d => d.Name, o => o.MapFrom(s => s.Meal.Name))
                .ForMember(d => d.Category, o => o.MapFrom(s => s.Meal.Category));

            CreateMap<Menu, MenuCatalogDto>()
                .ForMember(d => d.MenuId, o => o.MapFrom(s => s.Id))
                .ForMember(d => d.Meals, o => o.MapFrom(s => s.MenuMeals));

            CreateMap<DailyMenu, DailyMenuListDto>()
                .ForMember(d => d.DailyMenuId, o => o.MapFrom(s => s.Id))
                .ForMember(d => d.MenuId, o => o.MapFrom(s => s.MenuId))
                .ForMember(d => d.Date, o => o.MapFrom(s => s.Date))
                .ForMember(d => d.MealType, o => o.MapFrom(s => s.MealType))
                .ForMember(d => d.Meals, o => o.MapFrom(s => s.Menu.MenuMeals));
        }
    }
}
