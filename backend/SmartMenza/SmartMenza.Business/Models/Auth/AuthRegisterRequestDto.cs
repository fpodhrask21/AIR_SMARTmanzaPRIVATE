using System.ComponentModel.DataAnnotations;

namespace SmartMenza.Business.Models.Auth;

public class AuthRegisterRequestDto
{
    [Required(ErrorMessage = "Name is required.")]
    [MaxLength(40)]
    public string FirstName { get; set; } = string.Empty;

    [Required(ErrorMessage = "Surname is required.")]
    [MaxLength(40)]
    public string LastName { get; set; } = string.Empty;

    [Required(ErrorMessage = "Email is required.")]
    [EmailAddress(ErrorMessage = "Invalid email address.")]
    public string Email { get; set; } = string.Empty;

    [Required(ErrorMessage = "Password is required.")]
    [MinLength(6, ErrorMessage = "Password must be at least 6 characters long.")]
    public string Password { get; set; } = string.Empty;

    //[Required(ErrorMessage = "Confirm Password is required.")]
    //[Compare(nameof(Password), ErrorMessage = "Passwords do not match.")]
    //public string ConfirmPassword { get; set; } = string.Empty;
}