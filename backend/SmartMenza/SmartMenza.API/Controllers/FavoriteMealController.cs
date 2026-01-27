using AutoMapper;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;

namespace SmartMenza.API.Controllers
{
    /// <summary>
    /// Favoriti (Task #184): add/remove + provjera + lista favorita.
    /// </summary>
    [Route("api/favorites")]
    [ApiController]
    public class FavoriteMealController : ControllerBase
    {
        private readonly IRepository<FavoriteMeal> _favoriteRepo;
        private readonly IRepository<Meal> _mealRepo;
        private readonly IMapper _mapper;

        public FavoriteMealController(
            IRepository<FavoriteMeal> favoriteRepo,
            IRepository<Meal> mealRepo,
            IMapper mapper)
        {
            _favoriteRepo = favoriteRepo;
            _mealRepo = mealRepo;
            _mapper = mapper;
        }

        //NOVO: GET api/favorites?userId=123  -> SuccessfulResponseBody<MealDto>
        [HttpGet]
        public async Task<IActionResult> GetFavorites([FromQuery] int userId)
        {
            if (userId <= 0)
                return BadRequest("userId is required.");

            // 1) Dohvati sve MealId koje je korisnik označio kao favorit
            var favoriteMealIds = await _favoriteRepo.GetAll()
                .AsNoTracking()
                .Where(f => f.UserId == userId)
                .Select(f => f.MealId)
                .ToListAsync();

            if (favoriteMealIds.Count == 0)
                return Ok(new SuccessfulResponseBody<MealDto>(new List<MealDto>()));

            // 2) Dohvati Meal objekte (sa nutri vrijednostima i review-ima radi prosječne ocjene)
            var meals = await _mealRepo.GetAll()
                .AsNoTracking()
                .Where(m => favoriteMealIds.Contains(m.Id))
                .Include(m => m.NutritionalValue)
                .Include(m => m.Reviews)
                .ToListAsync();

            // 3) Mapiraj u MealDto i označi IsFavorite=true (jer su ovo favoriti)
            var dtos = _mapper.Map<List<MealDto>>(meals);
            foreach (var dto in dtos)
                dto.IsFavorite = true;

            return Ok(new SuccessfulResponseBody<MealDto>(dtos));
        }

        // POST api/favorites/{mealId}?userId=123
        [HttpPost("{mealId:int}")]
        public async Task<IActionResult> Add(int mealId, [FromQuery] int userId)
        {
            var exists = await _favoriteRepo.GetAll()
                .AnyAsync(x => x.UserId == userId && x.MealId == mealId);

            if (exists) return NoContent();

            _favoriteRepo.Add(new FavoriteMeal { UserId = userId, MealId = mealId });
            await _favoriteRepo.SaveAsync();

            return CreatedAtAction(nameof(IsFavorite), new { mealId, userId }, null);
        }

        // DELETE api/favorites/{mealId}?userId=123
        [HttpDelete("{mealId:int}")]
        public async Task<IActionResult> Remove(int mealId, [FromQuery] int userId)
        {
            var fav = await _favoriteRepo.GetAll()
                .FirstOrDefaultAsync(x => x.UserId == userId && x.MealId == mealId);

            if (fav == null) return NoContent();

            _favoriteRepo.Delete(fav);
            await _favoriteRepo.SaveAsync();

            return NoContent();
        }

        // GET api/favorites/{mealId}?userId=123 -> { isFavorite: true/false }
        [HttpGet("{mealId:int}")]
        public async Task<IActionResult> IsFavorite(int mealId, [FromQuery] int userId)
        {
            var isFav = await _favoriteRepo.GetAll()
                .AnyAsync(x => x.UserId == userId && x.MealId == mealId);

            return Ok(new { isFavorite = isFav });
        }
    }
}
