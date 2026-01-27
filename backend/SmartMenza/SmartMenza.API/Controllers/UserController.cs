using Microsoft.AspNetCore.Authorization;
using Microsoft.AspNetCore.Identity;
using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.User;
using SmartMenza.Business.Services.User;
using Microsoft.AspNetCore.Mvc;
using SmartMenza.Data.Entities;
using SmartMenza.Business.Models.ResponseWrappers;

namespace SmartMenza.API.Controllers
{
    [ApiController]
    [Route("api/[controller]")]
    public class UserController : ControllerBase
    {
        private readonly IUserService _userService;

        public UserController(IUserService userService)
        {
            _userService = userService;
        }

        [HttpGet("employees")]
        public async Task<ActionResult<List<UserResponseDto>>> GetEmployees()
        {
            var users = await _userService.GetEmployeesAsync();

            if (users == null)
            {
                return NotFound(new { message = "There are no users" });
            }   

            return Ok(new SuccessfulResponseBody<UserResponseDto>(users));
        }   



        [HttpPost]
        public async Task<IActionResult> CreateEmployee(UserCreateDto user)
        {

            var result = await _userService.CreateUserAsync(user);

            return Ok(result);
        }

        [HttpDelete("{userId}")]
        public async Task<ActionResult> DeleteUser(int userId)
        {
            await _userService.DeleteUserAsync(userId);

            return Ok(new { success = true, message = "User deleted successfully" });
        }
    }

}



