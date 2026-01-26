using Google.Apis.Auth;
using Microsoft.EntityFrameworkCore;
using Microsoft.Extensions.Configuration;
using SmartMenza.Business.Models.Auth;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;

namespace SmartMenza.Business.Services.Authentication.Strategies;

public class GoogleAuthStrategy : IAuthStrategy
{
    private readonly IRepository<Data.Entities.User> _userRepository;
    private readonly IRepository<UserAuthProvider> _authProviderRepository;
    private readonly IRepository<Data.Entities.Role> _roleRepository;
    private readonly IConfiguration _configuration;

    public GoogleAuthStrategy(
        IRepository<Data.Entities.User> userRepository,
        IRepository<UserAuthProvider> authProviderRepository,
        IRepository<Data.Entities.Role> roleRepository,
        IConfiguration configuration)
    {
        _userRepository = userRepository;
        _authProviderRepository = authProviderRepository;
        _roleRepository = roleRepository;
        _configuration = configuration;
    }

    public string ProviderName => "Google";
    
    public async Task<Data.Entities.User?> AuthenticateAsync(AuthLoginRequestDto request)
    {
            var googleTokenId = request.Password;

            if (string.IsNullOrEmpty(googleTokenId))
                throw new Exception("Google token is missing.");

            GoogleJsonWebSignature.Payload payload;
            try
            {
                var settings = new GoogleJsonWebSignature.ValidationSettings()
                {
                    Audience = new List<string>() { _configuration["Google:ClientId"] }
                };

                payload = await GoogleJsonWebSignature.ValidateAsync(googleTokenId, settings);
            }
            catch (InvalidJwtException)
            {
                return null; 
            }

            var email = payload.Email;
            var googleUserId = payload.Subject;

            // Provjeri postoji li korisnik s tim emailom u našoj bazi
            var user = await _userRepository.GetAll()
                .Include(u => u.Role)
                .Include(u => u.AuthProviders)
                .FirstOrDefaultAsync(u => u.Email == email);

            if (user == null)
            {
                return await RegisterInternalAsync(payload);
            }
            
            var provider = user.AuthProviders.FirstOrDefault(p => p.ProviderName == ProviderName);
            if (provider == null)
            {
                var newProvider = new UserAuthProvider
                {
                    UserId = user.Id,
                    ProviderName = ProviderName,
                    ProviderUserId = googleUserId,
                    CreatedAt = DateTime.UtcNow,
                    LastUsedAt = DateTime.UtcNow
                };
                _authProviderRepository.Add(newProvider);
                await _authProviderRepository.SaveAsync();
            }
            else
            {
                provider.LastUsedAt = DateTime.UtcNow;
                _authProviderRepository.Update(provider);
                await _authProviderRepository.SaveAsync();
            }

            return user;
        }

    public Task<Data.Entities.User?> RegisterAsync(AuthRegisterRequestDto request)
    {
        throw new InvalidOperationException("Use Login endpoint with Google token for registration.");
    }
    
    private async Task<Data.Entities.User> RegisterInternalAsync(GoogleJsonWebSignature.Payload payload)
    {
        var role = await _roleRepository.GetAsync(r => r.Name == "Student");
        if (role == null) throw new Exception("Role 'Student' not found.");

        var newUser = new Data.Entities.User
        {
            FirstName = payload.GivenName ?? "Unknown",
            LastName = payload.FamilyName ?? "Unknown",
            Email = payload.Email,
            RoleId = role.Id
        };

        _userRepository.Add(newUser);
        await _userRepository.SaveAsync();

        var authProvider = new UserAuthProvider
        {
            UserId = newUser.Id,
            ProviderName = ProviderName,
            ProviderUserId = payload.Subject, // Google ID
            CreatedAt = DateTime.UtcNow,
            LastUsedAt = DateTime.UtcNow
        };

        _authProviderRepository.Add(authProvider);
        await _authProviderRepository.SaveAsync();

        newUser.Role = role;
        return newUser;
    }
}
