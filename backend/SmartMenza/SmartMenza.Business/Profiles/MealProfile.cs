using AutoMapper;
using SmartMenza.Business.Models;
using SmartMenza.Business.Models.Menu;
using SmartMenza.Data.Entities;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Profiles
{
    public class MealProfile : Profile
    {
        public MealProfile()
        {
            CreateMap<Meal, MealDto>()
                .ForMember(d => d.AverageRating, o => o.MapFrom(s => s.Reviews.Any() ? Math.Round(s.Reviews.Average(r => r.Rating), 1) : 0))
                .ForMember(d => d.ReviewsCount, o => o.MapFrom(s => s.Reviews.Count));

            CreateMap<NutritionalValue, NutritionalValueDto>();
            
            CreateMap<Meal, MealInMenuDto>()
                .ForMember(d => d.Calories, o => o.MapFrom(s => s.NutritionalValue != null ? s.NutritionalValue.Calories : 0))
                .ForMember(d => d.Proteins, o => o.MapFrom(s => s.NutritionalValue != null ? s.NutritionalValue.Protein : 0))
                .ForMember(d => d.AverageRating, o => o.MapFrom(s => s.Reviews.Any() ? Math.Round(s.Reviews.Average(r => r.Rating), 1) : 0))
                .ForMember(d => d.ReviewCount, o => o.MapFrom(s => s.Reviews.Count));
        }
    }

}
