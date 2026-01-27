using AutoMapper;
using SmartMenza.Business.Models.User;
using SmartMenza.Data.Entities;

namespace SmartMenza.Business.Profiles
{
    public class UserDataProfile : Profile
    {
        public UserDataProfile()
        {
            CreateMap<UserData, UserDataDto>();
            CreateMap<UserDataUpsertDto, UserData>();
        }
    }
}
