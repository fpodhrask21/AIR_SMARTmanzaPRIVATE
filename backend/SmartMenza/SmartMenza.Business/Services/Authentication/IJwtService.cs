namespace SmartMenza.Business.Services.Authentication;

public interface IJwtService
{
    string GenerateJwtToken(User user);
    int? ValidateJwtToken(string token);
}