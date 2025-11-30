using SmartMenza.Business.Models;
using SmartMenza.Data.Generic;
using SmartMenza.Data.Entities;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using AutoMapper;
using Microsoft.EntityFrameworkCore;

namespace SmartMenza.Business.Services.NutritionalGoal
{
    public class NutritionalGoalService : INutritionalGoalService
    {
        private readonly IRepository<NutritionGoal> _repository;
        private readonly IMapper _mapper;

        public NutritionalGoalService(IRepository<NutritionGoal> repository, IMapper mapper) 
        {
            _repository = repository;
            _mapper = mapper;
        }

        public async Task<List<NutritionalGoalDto>> GetAllNutritionalGoals()
        {
            var nutritionGoals = await _repository.GetAll().ToListAsync();

            return _mapper.Map<List<NutritionalGoalDto>>(nutritionGoals);
        }

        public async Task<NutritionalGoalDto> GetNutritionalGoalByUserIdAsync(int userId)
        {
            var nutritionGoal = await _repository.GetByIdAsync(userId);

            if (nutritionGoal == null)
            {
                return null;
            }

            return _mapper.Map<NutritionalGoalDto>(nutritionGoal);
        }

        public async Task<NutritionalGoalDto> CreateNutritionalGoalAsync(NutritionalGoalDto dto)
        {
            var existingGoal = await _repository.GetAll().FirstOrDefaultAsync(g => g.UserId == dto.UserId);

            if (existingGoal != null)
            {
                return null;
            }

            var newGoal = _mapper.Map<NutritionGoal>(dto);

            _repository.Add(newGoal);
            await _repository.SaveAsync();

            return _mapper.Map<NutritionalGoalDto>(newGoal);
        }

        public async Task<NutritionalGoalDto> UpdateNutritionalGoalAsync(int userId, NutritionalGoalDto dto)
        {
            var existingGoal = await _repository.GetAll().FirstOrDefaultAsync(g => g.UserId == userId);

            if (existingGoal == null)
            {
                return null;
            }

            existingGoal.DailyCalories = dto.DailyCalories;
            existingGoal.DailyProtein = dto.DailyProtein;
            existingGoal.DailyFat = dto.DailyFat;
            
            _repository.Update(existingGoal);
            await _repository.SaveAsync();

            return _mapper.Map<NutritionalGoalDto>(existingGoal);
        }

        public async Task DeleteNutritionalGoalAsync(int userId)
        {
            var nutritionGoal = await _repository.GetAll().FirstOrDefaultAsync(g => g.UserId == userId);
            if (nutritionGoal == null)
            {
                return;
            }

            _repository.Delete(nutritionGoal);
            await _repository.SaveAsync();
        }


    }
}
