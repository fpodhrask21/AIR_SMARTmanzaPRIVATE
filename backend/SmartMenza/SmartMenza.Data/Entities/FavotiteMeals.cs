using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;

namespace SmartMenza.Data.Entities
{
    /// <summary>
    /// Task #184: tablica koja pamti korisnikova "omiljena" jela.
    /// </summary>
    public class FavoriteMeal
    {
        public int Id { get; set; }
        public DateTime CreatedAt { get; set; } = DateTime.UtcNow;

        public int UserId { get; set; }
        public User User { get; set; } = null!;

        public int MealId { get; set; }
        public Meal Meal { get; set; } = null!;
    }

    public class FavoriteMealConfiguration : IEntityTypeConfiguration<FavoriteMeal>
    {
        public void Configure(EntityTypeBuilder<FavoriteMeal> builder)
        {
            builder.ToTable("FavoriteMeals");
            builder.HasKey(x => x.Id);

            builder.Property(x => x.CreatedAt).IsRequired();

            // Jedan favorit po korisniku i jelu
            builder.HasIndex(x => new { x.UserId, x.MealId }).IsUnique();

            builder.HasOne(x => x.User)
                .WithMany()
                .HasForeignKey(x => x.UserId)
                .OnDelete(DeleteBehavior.Cascade);

            builder.HasOne(x => x.Meal)
                .WithMany()
                .HasForeignKey(x => x.MealId)
                .OnDelete(DeleteBehavior.Cascade);
        }
    }
}

