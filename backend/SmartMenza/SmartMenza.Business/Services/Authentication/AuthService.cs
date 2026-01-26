using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Auth;
using SmartMenza.Business.Services.Authentication.Strategies;
using SmartMenza.Data.Generic;

namespace SmartMenza.Business.Services.Authentication;

public class AuthService : IAuthService
{
    private readonly IEnumerable<IAuthStrategy> _strategies;
    private readonly IJwtService _jwtService;

    public AuthService(IEnumerable<IAuthStrategy> strategies, IJwtService jwtService)
    {
        _strategies = strategies;
        _jwtService = jwtService;
    }

    public async Task<AuthResponseDto> LoginAsync(AuthLoginRequestDto request)
    {
        var providerName = string.IsNullOrEmpty(request.Provider) ? "Standard" : request.Provider;

        var strategy = _strategies.FirstOrDefault(s => s.ProviderName == providerName);        
        
        //baca exception s invalid podacima
        var user = await strategy.AuthenticateAsync(request);
        if (user == null) 
            return new AuthResponseDto { Success = false, Errors = new() { "Invalid credentials" } };

        var token = _jwtService.GenerateJwtToken(user);
        return CreateAuthResponse(user, token);
    }

    public async Task<AuthResponseDto> RegisterAsync(AuthRegisterRequestDto request)
    {
        var strategy = _strategies.FirstOrDefault(s => s.ProviderName == "Standard");
        
        try 
        {
            var user = await strategy.RegisterAsync(request);
            var token = _jwtService.GenerateJwtToken(user);
            return CreateAuthResponse(user, token);
        }
        catch (Exception ex)
        {
            return new AuthResponseDto { Success = false, Errors = new() { ex.Message } };
        }
    }

    private AuthResponseDto CreateAuthResponse(Data.Entities.User user, string token)
    {
        return new AuthResponseDto
        {
            Success = true,
            Token = token,
            User = new UserInfoDto
            {
                Id = user.Id,
                Email = user.Email,
                FirstName = user.FirstName,
                LastName = user.LastName,
                Role = user.Role.Name
            }
        };
    }
}