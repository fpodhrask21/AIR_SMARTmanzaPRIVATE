namespace SmartMenza.Business.Models.Auth;

public class AuthResponseDto
{
    public bool Success { get; set; }
    public string? Token { get; set; }
    public UserInfoDto? User { get; set; }
    public List<string> Errors { get; set; } = new();
}