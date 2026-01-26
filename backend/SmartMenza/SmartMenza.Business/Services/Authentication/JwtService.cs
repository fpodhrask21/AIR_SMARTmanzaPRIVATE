using System.IdentityModel.Tokens.Jwt;
using System.Security.Claims;
using Microsoft.Extensions.Configuration;
using Microsoft.IdentityModel.Tokens;
using SmartMenza.Business.Configuration;
using SmartMenza.Data.Entities;

namespace SmartMenza.Business.Services.Authentication;

public class JwtService : IJwtService
{
    private readonly IConfiguration _configuration;

    public JwtService(IConfiguration configuration)
    {
        _configuration = configuration;
    }

    public string GenerateJwtToken(Data.Entities.User user)
    {
        var roleName = user.Role?.Name
            ?? throw new InvalidOperationException($"User {user.Id} has no assigned role");

        var key = JwtTokenConfig.GetSecurityKey(_configuration);
        var credentials = new SigningCredentials(key, SecurityAlgorithms.HmacSha256);

        var claims = new[]
        {
            new Claim(ClaimTypes.NameIdentifier, user.Id.ToString()),
            new Claim(ClaimTypes.Email, user.Email),
            new Claim(ClaimTypes.Role, roleName),
            new Claim(ClaimTypes.GivenName, user.FirstName),
            new Claim(ClaimTypes.Surname, user.LastName)
        };

        var issuer = _configuration["Jwt:Issuer"]
            ?? throw new InvalidOperationException("JWT:Issuer is missing");
        var audience = _configuration["Jwt:Audience"]
            ?? throw new InvalidOperationException("JWT:Audience is missing");

        var token = new JwtSecurityToken(
            issuer: issuer,
            audience: audience,
            claims: claims,
            expires: DateTime.UtcNow.AddHours(24),
            signingCredentials: credentials
        );

        return new JwtSecurityTokenHandler().WriteToken(token);
    }

    public int? ValidateJwtToken(string token)
    {
        var tokenHandler = new JwtSecurityTokenHandler();
        var validationParams = JwtTokenConfig.GetValidationParameters(_configuration);

        try
        {
            var principal = tokenHandler.ValidateToken(token, validationParams, out _);
            var userIdClaim = principal.FindFirst(ClaimTypes.NameIdentifier)?.Value;

            return userIdClaim != null ? int.Parse(userIdClaim) : null;
        }
        catch (SecurityTokenException)
        {
            // Token is invalid, expired, or tampered
            return null;
        }
        catch (Exception)
        {
            // Unexpected error 
            return null;
        }
    }
}
