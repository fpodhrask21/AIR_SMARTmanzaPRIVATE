
namespace SmartMenza.Business.Services.Authentication;

public interface IJwtService
{
    string GenerateJwtToken(Data.Entities.User user);
    int? ValidateJwtToken(string token);
}