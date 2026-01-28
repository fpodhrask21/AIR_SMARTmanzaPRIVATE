using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Business.Models.User;
using SmartMenza.Business.Services.UserData;


namespace SmartMenza.API.Controllers
{
    [ApiController]
    [Route("api/[controller]")]
    public class UserDataController : ControllerBase
    {
        private readonly IUserDataService _service;

        public UserDataController(IUserDataService service)
        {
            _service = service;
        }

        [HttpGet("{userId:int}")]
        public async Task<ActionResult<SuccessfulResponseBody<UserDataDto>>> Get(int userId)
        {
            var data = await _service.GetAsync(userId);
            if (data == null) return NotFound();

            return Ok(new SuccessfulResponseBody<UserDataDto>(data));
        }

        [HttpPost("{userId:int}")]
        public async Task<ActionResult<SuccessfulResponseBody<UserDataDto>>> Upsert(int userId, [FromBody] UserDataUpsertDto dto)
        {
            var saved = await _service.UpsertAsync(userId, dto);
            return Ok(new SuccessfulResponseBody<UserDataDto>(saved));
        }
    }
}
