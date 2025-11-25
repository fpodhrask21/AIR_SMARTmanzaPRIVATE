using System.Text;
using Microsoft.Extensions.Configuration;
using Microsoft.IdentityModel.Tokens;

namespace SmartMenza.Business.Configuration;

public static class JwtTokenConfig
{
    public static TokenValidationParameters GetValidationParameters(IConfiguration configuration)
    {
        var jwtKey = configuration["Jwt:Key"]
                     ?? throw new InvalidOperationException("JWT:Key is missing");

        if (jwtKey.Length < 32)
            throw new InvalidOperationException("JWT:Key must be at least 256 bits");

        return new TokenValidationParameters
        {
            ValidateIssuerSigningKey = true,
            IssuerSigningKey = new SymmetricSecurityKey(Encoding.UTF8.GetBytes(jwtKey)),

            ValidateIssuer = true,
            ValidIssuer = configuration["Jwt:Issuer"]
                          ?? throw new InvalidOperationException("JWT:Issuer missing"),

            ValidateAudience = true,
            ValidAudience = configuration["Jwt:Audience"]
                            ?? throw new InvalidOperationException("JWT:Audience missing"),

            ValidateLifetime = true,
            ClockSkew = TimeSpan.Zero
        };
    }

    public static SymmetricSecurityKey GetSecurityKey(IConfiguration configuration)
    {
        var jwtKey = configuration["Jwt:Key"]
                     ?? throw new InvalidOperationException("JWT:Key missing");

        if (jwtKey.Length < 32)
            throw new InvalidOperationException("JWT:Key must be at least 256 bits");

        return new SymmetricSecurityKey(Encoding.UTF8.GetBytes(jwtKey));
    }
}