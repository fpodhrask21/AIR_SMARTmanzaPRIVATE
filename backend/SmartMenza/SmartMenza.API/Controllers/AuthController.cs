using Microsoft.AspNetCore.Authorization;
using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.Auth;
using SmartMenza.Business.Services.Authentication;

// For more information on enabling Web API for empty projects, visit https://go.microsoft.com/fwlink/?LinkID=397860

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class AuthController : ControllerBase
    {
        private readonly IAuthService _authService;
        
        public AuthController(IAuthService authService)
        {
            _authService = authService;
        }
        
        [HttpPost("login")]
        [AllowAnonymous]
        public async Task<ActionResult<AuthResponseDto>> Login([FromBody] AuthLoginRequestDto request)
        {
            var result = await _authService.LoginAsync(request);

            if (!result.Success)
                return Unauthorized(result);
            return Ok(result);
        }    
        
        [HttpPost("register")]
        [AllowAnonymous]
        public async Task<ActionResult<AuthResponseDto>> Register([FromBody] AuthRegisterRequestDto request)
        {
            if (request.Password != request.ConfirmPassword)
            {
                return BadRequest(new AuthResponseDto 
                { 
                    Success = false, 
                    Errors = new List<string> { "Lozinke se ne podudaraju." } 
                });
            }

            var result = await _authService.RegisterAsync(request);

            if (!result.Success) return BadRequest(result);
            
            return Ok(result);
        }
    }
}
