namespace SmartMenza.Business.Models.Recommendation
{
    public class RecommendedMealDto
    {
        public string Name { get; set; } = string.Empty;
        public int Calories { get; set; }
        public int Protein { get; set; }
        public int GoalMatchPercentage { get; set; }
    }
}
