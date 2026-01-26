using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.User;
using SmartMenza.Business.Services.User;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;

namespace SmartMenza.Business.Services
{
    public class UserService : IUserService
    {
        private readonly IRepository<Data.Entities.User> _userRepository;
        private readonly IRepository<UserAuthProvider> _authProviderRepository;
        //private readonly IPasswordHasher<User> _passwordHasher; Koristiti BCrypt
        private readonly IMapper _mapper;

        public UserService(
            IRepository<Data.Entities.User> userRepository,
            IRepository<UserAuthProvider> authProviderRepository,
            IMapper mapper)
        {
            _userRepository = userRepository;
            _authProviderRepository = authProviderRepository;
            _mapper = mapper;
        }

        public async Task<List<UserResponseDto>> GetEmployeesAsync()
        {
            var users = await _userRepository.GetAll()
                .Where(u => u.Role.Name == "Employee")
                .ToListAsync();

            return _mapper.Map<List<UserResponseDto>>(users);
        }

        public async Task<UserResponseDto> CreateUserAsync(UserCreateDto dto)
        {
            var exists = await _userRepository.GetAll()
                .AnyAsync(u => u.Email == dto.Email);

            if (exists)
                return null;


            var user = _mapper.Map<Data.Entities.User>(dto);

            _userRepository.Add(user);
            await _userRepository.SaveAsync();

            var passwordHash = BCrypt.Net.BCrypt.HashPassword(dto.Password);

            var authProvider = new UserAuthProvider
            {
                UserId = user.Id,
                ProviderName = "Standard",
                ProviderUserId = null,
                PasswordHash = passwordHash,
                CreatedAt = DateTime.UtcNow
            };

            _authProviderRepository.Add(authProvider);
            await _authProviderRepository.SaveAsync();

            return _mapper.Map<UserResponseDto>(user);
        }

        public async Task<UserResponseDto?> UpdateUserAsync(int userId, UserUpdateDto dto)
        {
            var user = await _userRepository.GetAll()
                .FirstOrDefaultAsync(u => u.Id == userId);

            if (user == null)
                return null;

            user.FirstName = dto.FirstName;
            user.LastName = dto.LastName;
            user.Role.Name = dto.Role;

            _userRepository.Update(user);
            await _userRepository.SaveAsync();

            return _mapper.Map<UserResponseDto>(user);
        }

        public async Task<bool> DeleteUserAsync(int userId)
        {
            var user = await _userRepository.GetAll()
                .Include(u => u.AuthProviders)
                .FirstOrDefaultAsync(u => u.Id == userId);

            if (user == null)
                return false;

            _userRepository.Delete(user);
            await _userRepository.SaveAsync();

            return true;
        }
    }
}
