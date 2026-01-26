using AutoMapper;
using SmartMenza.Business.Models.ReviewReport;
using SmartMenza.Data.Entities;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Profiles
{
    public class ReviewReportProfile : Profile
    {
        public ReviewReportProfile()
        {
            CreateMap<ReviewReportDetailsDto, ReviewReport>();
            CreateMap<ReviewReport, ReviewReportDetailsDto>()
                 .ForMember(dest => dest.ReporterName, opt => opt.MapFrom(src => src.ReporterUser.FirstName + " " + src.ReporterUser.LastName))
                 .ForMember(dest => dest.Comment, opt => opt.MapFrom(src => src.Review.Comment));
            CreateMap<ReviewReport, ReviewReport>();
            CreateMap<ReviewReportCreateDto, ReviewReport>();
        }
    }
}

