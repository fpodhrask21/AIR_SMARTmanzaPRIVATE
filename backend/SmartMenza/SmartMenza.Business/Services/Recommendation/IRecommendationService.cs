using SmartMenza.Business.Models.Recommendation;

namespace SmartMenza.Business.Services.Recommendation
{
    public interface IRecommendationService
    {
        Task<List<RecommendedMealDto>> GetPersonalizedRecommendationsAsync(
            int studentId,
            DateTime? date = null,
            string? mealType = null);
    }
}
