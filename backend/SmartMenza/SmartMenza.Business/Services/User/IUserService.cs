using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using SmartMenza.Business.Models.User;

namespace SmartMenza.Business.Services.User
{
    public interface IUserService
    {
        Task<List<UserResponseDto>> GetEmployeesAsync();
        Task<UserResponseDto> CreateUserAsync(UserCreateDto dto);
        Task<UserResponseDto?> UpdateUserAsync(int userId, UserUpdateDto dto);
        Task<bool> DeleteUserAsync(int userId);
    }

}
