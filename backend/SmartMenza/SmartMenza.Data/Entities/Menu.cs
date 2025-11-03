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
        public required string MealType { get; set; }

        public ICollection<MenuMeal> MenuMeals { get; set; } = new List<MenuMeal>();

        public int EmployeeId { get; set; }
        public Employee Employee { get; set; } = null!;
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

            builder.HasOne(m => m.Employee)
                   .WithMany(e => e.Menus)
                   .HasForeignKey(m => m.EmployeeId)
                   .OnDelete(DeleteBehavior.Restrict);

            builder.HasMany(m => m.MenuMeals)
                   .WithOne(mm => mm.Menu)
                   .HasForeignKey(mm => mm.MenuId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }

}
