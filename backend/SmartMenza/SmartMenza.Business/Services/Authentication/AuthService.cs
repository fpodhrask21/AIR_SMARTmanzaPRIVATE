using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Auth;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;

namespace SmartMenza.Business.Services.Authentication;

public class AuthService : IAuthService
{
    private readonly IRepository<User> _userRepository;
    private readonly IRepository<UserAuthProvider> _authProviderRepository;
    private readonly IJwtService _jwtService;

    public AuthService(
        IRepository<User> userRepository,
        IRepository<UserAuthProvider> authProviderRepository,
        IJwtService jwtService)
    {
        _userRepository = userRepository;
        _authProviderRepository = authProviderRepository;
        _jwtService = jwtService;
    }

    public async Task<AuthResponseDto> LoginAsync(AuthLoginRequestDto request)
    {
        var user = await _userRepository.GetAll()
            .Include(u => u.Role)
            .Include(u => u.AuthProviders)
            .FirstOrDefaultAsync(u => u.Email == request.Email);

        if (user == null)
        {
            return new AuthResponseDto
            {
                Success = false,
                Errors = new List<string> { "Invalid email or password" }
            };
        }

        var authProvider = user.AuthProviders
            .FirstOrDefault(p => p.ProviderName == "Standard");

        if (authProvider?.PasswordHash == null)
        {
            return new AuthResponseDto
            {
                Success = false,
                Errors = new List<string> { "Invalid email or password" }
            };
        }

        if (!BCrypt.Net.BCrypt.Verify(request.Password, authProvider.PasswordHash))
        {
            return new AuthResponseDto
            {
                Success = false,
                Errors = new List<string> { "Invalid email or password" }
            };
        }

        authProvider.LastUsedAt = DateTime.UtcNow;
        _authProviderRepository.Update(authProvider);
        await _authProviderRepository.SaveAsync();

        var token = _jwtService.GenerateJwtToken(user);

        return new AuthResponseDto
        {
            Success = true,
            Token = token,
            User = new UserInfoDto
            {
                Id = user.Id,
                FirstName = user.FirstName,
                LastName = user.LastName,
                Email = user.Email,
                Role = user.Role.Name
            }
        };
    }

    public Task<AuthResponseDto> RegisterAsync(AuthRegisterRequestDto request)
    {
        throw new NotImplementedException();
    }
}
