using SmartMenza.Business.Models.Auth;

namespace SmartMenza.Business.Services.Authentication;

public interface IAuthService
{
    Task<AuthResponseDto> LoginAsync(AuthLoginRequestDto request);
    Task<AuthResponseDto> RegisterAsync(AuthRegisterRequestDto request);
}