using AutoMapper;
using SmartMenza.Business.Models.Review;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Profiles
{
    public class ReviewProfile : Profile
    {
        public ReviewProfile() 
        {
            CreateMap<ReviewCreateDto, Data.Entities.Review>();
            CreateMap<Data.Entities.Review, ReviewResponseDto>();
            CreateMap<ReviewResponseDto, Data.Entities.Review>();
            CreateMap<Data.Entities.Review, ReviewCreateDto>();
        }
    }
}
