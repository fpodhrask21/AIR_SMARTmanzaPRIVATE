using AutoMapper;
using SmartMenza.Business.Models.Review;
using SmartMenza.Data.Entities;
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
            CreateMap<ReviewCreateDto, Review>();
            CreateMap<Review, ReviewResponseDto>();
            CreateMap<ReviewResponseDto, Review>();
            CreateMap<Review, ReviewCreateDto>();
        }
    }
}
