using AutoMapper;
using SmartMenza.Business.Models.User;
using SmartMenza.Data.Entities;

namespace SmartMenza.Business.Profiles
{
    public class UserProfile : Profile
    {
        public UserProfile()
        {
            CreateMap<User, UserResponseDto>();
            CreateMap<UserCreateDto, User>();
        }
    }
}
