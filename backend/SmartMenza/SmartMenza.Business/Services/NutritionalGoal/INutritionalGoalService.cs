using SmartMenza.Business.Models;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.NutritionalGoal
{
    public interface INutritionalGoalService
    {
        Task<NutritionalGoalDto> GetNutritionalGoalByUserIdAsync(int userId);

        Task<List<NutritionalGoalDto>> GetAllNutritionalGoals();

        Task<NutritionalGoalDto> CreateNutritionalGoalAsync(NutritionalGoalDto dto);

        Task<NutritionalGoalDto> UpdateNutritionalGoalAsync(int userId, NutritionalGoalDto dto);

        Task DeleteNutritionalGoalAsync(int userId);
    }
}
