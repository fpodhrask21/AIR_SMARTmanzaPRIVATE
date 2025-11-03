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
        public required string Name { get; set; }
        public required string Description { get; set; }
        public required string ImageUrl { get; set; }
        public required string Category { get; set; }

        public ICollection<MenuMeal> MenuMeals { get; set; } = new List<MenuMeal>();
        public NutritionalValue? NutritionalValue { get; set; } = null!;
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

            builder.HasOne(m => m.NutritionalValue)
                   .WithOne(nv => nv.Meal)
                   .HasForeignKey<NutritionalValue>(nv => nv.MealId)
                   .OnDelete(DeleteBehavior.Cascade);

            builder.HasMany(m => m.Reviews)
                   .WithOne(r => r.Meal)
                   .HasForeignKey(r => r.MealId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }
}
