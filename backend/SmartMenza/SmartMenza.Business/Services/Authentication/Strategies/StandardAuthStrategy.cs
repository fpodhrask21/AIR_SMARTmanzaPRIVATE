namespace SmartMenza.Business.Services.Authentication.Strategies;

using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Auth;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;

public class StandardAuthStrategy : IAuthStrategy
{
    private readonly IRepository<User> _userRepository;
    private readonly IRepository<UserAuthProvider> _authProviderRepository;
    private readonly IRepository<Role> _roleRepository;

    public StandardAuthStrategy(
        IRepository<User> userRepository, 
        IRepository<UserAuthProvider> authProviderRepository,
        IRepository<Role> roleRepository)
    {
        _userRepository = userRepository;
        _authProviderRepository = authProviderRepository;
        _roleRepository = roleRepository;
    }

    public string ProviderName => "Standard";

    public async Task<User?> AuthenticateAsync(AuthLoginRequestDto request)
    {
        var user = await _userRepository.GetAll()
            .Include(u => u.Role)
            .Include(u => u.AuthProviders)
            .FirstOrDefaultAsync(u => u.Email == request.Email);

        if (user == null) return null;

        var provider = user.AuthProviders.FirstOrDefault(p => p.ProviderName == ProviderName);
        if (provider == null || provider.PasswordHash == null) return null;

        bool isValid = BCrypt.Net.BCrypt.Verify(request.Password, provider.PasswordHash);
        return isValid ? user : null;
    }

    public async Task<User?> RegisterAsync(AuthRegisterRequestDto request)
    {
        bool exists = await _userRepository.ExistsAsync(u => u.Email == request.Email);
        if (exists) throw new Exception("Email already exists.");
        
        // TODO: Hardkodirano zasad
        var role = await _roleRepository.GetAsync(r => r.Name == "Student"); 
        if (role == null) throw new Exception("Role 'Student' not found in DB.");
        
        var newUser = new User
        {
            FirstName = request.FirstName,
            LastName = request.LastName,
            Email = request.Email,
            RoleId = role.Id
        };
        _userRepository.Add(newUser);
        await _userRepository.SaveAsync();

        var authProvider = new UserAuthProvider
        {
            UserId = newUser.Id,
            ProviderName = ProviderName,
            PasswordHash = BCrypt.Net.BCrypt.HashPassword(request.Password),
            CreatedAt = DateTime.UtcNow
        };
        _authProviderRepository.Add(authProvider);
        await _authProviderRepository.SaveAsync();

        newUser.Role = role; 
        return newUser;
    }
}