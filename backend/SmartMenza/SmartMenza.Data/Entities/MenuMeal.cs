using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class MenuMeal
    {
        public int Id { get; set; }

        public int MenuId { get; set; }
        public Menu Menu { get; set; } = null!;

        public int MealId { get; set; }
        public Meal Meal { get; set; } = null!;
    }

    public class MenuMealConfiguration : IEntityTypeConfiguration<MenuMeal>
    {
        public void Configure(EntityTypeBuilder<MenuMeal> builder)
        {
            builder.ToTable("MenuMeals");
            builder.HasKey(mm => mm.Id);

            // Relacija prema Menu
            builder.HasOne(mm => mm.Menu)
                   .WithMany(m => m.MenuMeals)
                   .HasForeignKey(mm => mm.MenuId)
                   .OnDelete(DeleteBehavior.Cascade);

            // Relacija prema Meal
            builder.HasOne(mm => mm.Meal)
                   .WithMany(m => m.MenuMeals)
                   .HasForeignKey(mm => mm.MealId)
                   .OnDelete(DeleteBehavior.Restrict);
        }
    }
}
