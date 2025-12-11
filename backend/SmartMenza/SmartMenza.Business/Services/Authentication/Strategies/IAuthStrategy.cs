namespace SmartMenza.Business.Services.Authentication.Strategies;

using SmartMenza.Business.Models.Auth;
using SmartMenza.Data.Entities;

public interface IAuthStrategy
{
    string ProviderName { get; }
    Task<User?> AuthenticateAsync(AuthLoginRequestDto request);
    Task<User?> RegisterAsync(AuthRegisterRequestDto request);
}