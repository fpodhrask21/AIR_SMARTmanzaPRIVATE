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
        public ICollection<MenuMeal> MenuMeals { get; set; } = new List<MenuMeal>();

        public int CreatorId { get; set; }
        public User Creator { get; set; } = null!;
        public ICollection<DailyMenu> DailyMenus { get; set; } = new List<DailyMenu>();
    }

    public class MenuConfiguration : IEntityTypeConfiguration<Menu>
    {
        public void Configure(EntityTypeBuilder<Menu> builder)
        {
            builder.ToTable("Menus");
            builder.HasKey(m => m.Id);

            builder.HasOne(m => m.Creator)
                   .WithMany(u => u.CreatedMenus)
                   .HasForeignKey(m => m.CreatorId)
                   .OnDelete(DeleteBehavior.Restrict);

            builder.HasMany(m => m.MenuMeals)
                   .WithOne(mm => mm.Menu)
                   .HasForeignKey(mm => mm.MenuId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }

}

}
