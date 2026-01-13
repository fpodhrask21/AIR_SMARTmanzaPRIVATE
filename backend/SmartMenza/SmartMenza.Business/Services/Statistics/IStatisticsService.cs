using SmartMenza.Business.Models.Statistics;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Statistics
{
    public interface IStatisticsService
    {
        Task<List<RatedMealDto>> GetTopRatedMealsAsync();
        Task<List<RatedMealDto>> GetWorstRatedMealsAsync();
        Task<List<MostReviewedMealsStatisticsDto>> GetMostReviewedMealsAsync();
        Task<List<ProblematicMealDto>> GetMostProblematicMealAsync();
        Task<StatisticsExportDto> GetExportStatisticsAsync(DateTime from, DateTime to);
        //Task<UserWithMostReviewsDto> GetUserWithMostReviewsAsync();
        //Task<MonthlyReviewStatsDto> GetMonthlyReviewStatisticsAsync(int year, int month

    }
}
