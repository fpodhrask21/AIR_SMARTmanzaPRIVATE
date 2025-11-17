using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Menu
    {
        public int Id { get; set; }
        public DateTime Date { get; set; }
        public string MealType { get; set; } = string.Empty; // "Doručak", "Ručak", "Večera"

        public ICollection<MenuMeal> MenuMeals { get; set; } = new List<MenuMeal>();

        public int CreatorId { get; set; }
        public User Creator { get; set; } = null!;
    }

    public class MenuConfiguration : IEntityTypeConfiguration<Menu>
    {
        public void Configure(EntityTypeBuilder<Menu> builder)
        {
            builder.ToTable("Menus");
            builder.HasKey(m => m.Id);

            builder.Property(m => m.Date)
                   .IsRequired();

            builder.Property(m => m.MealType)
                   .HasMaxLength(20)
                   .IsRequired();

            // Relacija: Menu -> User (Creator)
            builder.HasOne(m => m.Creator)
                   .WithMany(u => u.CreatedMenus)
                   .HasForeignKey(m => m.CreatorId)
                   .OnDelete(DeleteBehavior.Restrict);

            // Relacija: Menu -> MenuMeals
            builder.HasMany(m => m.MenuMeals)
                   .WithOne(mm => mm.Menu)
                   .HasForeignKey(mm => mm.MenuId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }

}
