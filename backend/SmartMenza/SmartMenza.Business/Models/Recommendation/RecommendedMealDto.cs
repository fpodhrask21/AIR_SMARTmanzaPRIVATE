namespace SmartMenza.Business.Models.Recommendation
{
    public class RecommendedMealDto
    {
        public string Name { get; set; } = string.Empty;
        public int Calories { get; set; }

        // Frontend očekuje protein kao decimalan broj.
        public double Protein { get; set; }

        // 0..100
        public double GoalMatchPercentage { get; set; }

        // Task #186/#184
        public bool LearnedFromPreferences { get; set; }

        // Task #184
        public int PreferenceScore { get; set; }

        // Task #451
        public bool HasGoal { get; set; }
    }
}
