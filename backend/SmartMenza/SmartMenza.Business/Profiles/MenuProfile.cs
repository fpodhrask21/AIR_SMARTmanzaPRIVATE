using AutoMapper;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Data.Entities;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Profiles
{
    public class MenuProfile : Profile
    {
        public MenuProfile()
        {
            CreateMap<Menu, DailyMenuListDto>()
                .ForMember(dest => dest.Name,
                    opt => opt.MapFrom(src => $"Meni {src.Id}"))
                .ForMember(dest => dest.Summary,
                    opt => opt.MapFrom(src =>
                        string.Join(", ",
                            src.MenuMeals.Select(mm =>
                                mm.Meal.Name))));

            CreateMap<Menu, MenuDetailsDto>()
                .ForMember(dest => dest.Name,
                    opt => opt.MapFrom(src => $"Meni {src.Id}"))
                .ForMember(dest => dest.Meals,
                    opt => opt.MapFrom(src => src.MenuMeals));

            CreateMap<MenuMeal, MealInMenuDto>()
                .ForMember(dest => dest.Id,
                    opt => opt.MapFrom(src => src.Meal.Id))
                .ForMember(dest => dest.Name,
                    opt => opt.MapFrom(src => src.Meal.Name))
                .ForMember(dest => dest.ImageUrl,
                    opt => opt.MapFrom(src => src.Meal.ImageUrl))
                .ForMember(dest => dest.Calories,
                    opt => opt.MapFrom(src => src.Meal.NutritionalValue != null
                        ? src.Meal.NutritionalValue.Calories
                        : 0))
                .ForMember(dest => dest.Proteins,
                    opt => opt.MapFrom(src => src.Meal.NutritionalValue != null
                        ? src.Meal.NutritionalValue.Protein
                        : 0))
                .ForMember(dest => dest.AverageRating,
                    opt => opt.MapFrom(src =>
                        src.Meal.Reviews.Any()
                            ? Math.Round(src.Meal.Reviews.Average(r => r.Rating), 1)
                            : 0))
                .ForMember(dest => dest.ReviewCount,
                    opt => opt.MapFrom(src => src.Meal.Reviews.Count));
        }
    }
}
