using SmartMenza.Business.Models.User;

namespace SmartMenza.Business.Services.UserData
{
    public interface IUserDataService
    {
        Task<UserDataDto?> GetAsync(int userId);
        Task<UserDataDto> UpsertAsync(int userId, UserDataUpsertDto dto);
    }
}
