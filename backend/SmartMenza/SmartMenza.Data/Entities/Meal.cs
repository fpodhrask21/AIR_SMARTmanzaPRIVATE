using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Meal
    {
        public int Id { get; set; }
        public string Name { get; set; } = string.Empty;
        public string Description { get; set; } = string.Empty;
        public string ImageUrl { get; set; } = string.Empty;
        public string Category { get; set; } = string.Empty;

        public ICollection<MenuMeal> MenuMeals { get; set; } = new List<MenuMeal>();
        public NutritionalValue? NutritionalValue { get; set; }
        public ICollection<Review> Reviews { get; set; } = new List<Review>();
    }

    public class MealConfiguration : IEntityTypeConfiguration<Meal>
    {
        public void Configure(EntityTypeBuilder<Meal> builder)
        {
            builder.ToTable("Meals");
            builder.HasKey(m => m.Id);

            builder.Property(m => m.Name)
                   .HasMaxLength(100)
                   .IsRequired();

            builder.Property(m => m.Description)
                   .HasMaxLength(300);

            builder.Property(m => m.ImageUrl)
                   .HasMaxLength(200);

            builder.Property(m => m.Category)
                   .HasMaxLength(50);

            // Relacija: Meal -> NutritionalValue (1:1)
            builder.HasOne(m => m.NutritionalValue)
                   .WithOne(nv => nv.Meal)
                   .HasForeignKey<NutritionalValue>(nv => nv.MealId)
                   .OnDelete(DeleteBehavior.Cascade);

            // Relacija: Meal -> Reviews
            builder.HasMany(m => m.Reviews)
                   .WithOne(r => r.Meal)
                   .HasForeignKey(r => r.MealId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }
}
