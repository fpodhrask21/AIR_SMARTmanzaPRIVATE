using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;

namespace SmartMenza.Data.Entities
{
    public class NutritionGoal
    {
        public int Id { get; set; }
        public int DailyCalories { get; set; }
        public int DailyProtein { get; set; }
        public int DailyFat { get; set; }
        public int DailyCarbs { get; set; }
        public int DailySalt { get; set; }
        public int DailySugar { get; set; }
        public int UserId { get; set; }
        public User User { get; set; } = null!;
    }

    public class NutritionGoalConfiguration : IEntityTypeConfiguration<NutritionGoal>
    {
        public void Configure(EntityTypeBuilder<NutritionGoal> builder)
        {
            builder.ToTable("NutritionGoals");
            builder.HasKey(ng => ng.Id);

            builder.Property(ng => ng.DailyCalories)
                   .IsRequired();

            builder.Property(ng => ng.DailyProtein)
                   .IsRequired();

            builder.Property(ng => ng.DailyFat)
                   .IsRequired();

            builder.Property(ng => ng.DailyCarbs).IsRequired();
            builder.Property(ng => ng.DailySalt).IsRequired();
            builder.Property(ng => ng.DailySugar).IsRequired();

        }
    }
}
