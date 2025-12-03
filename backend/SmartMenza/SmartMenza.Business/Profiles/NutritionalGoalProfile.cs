using AutoMapper;
using SmartMenza.Business.Models;
using SmartMenza.Data.Entities;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Profiles
{
    public class NutritionalGoalProfile : Profile
    {
        public NutritionalGoalProfile() 
        {
            CreateMap<NutritionalGoalDto, NutritionGoal>();
            CreateMap<NutritionGoal, NutritionalGoalDto>();
        }
    }
}
