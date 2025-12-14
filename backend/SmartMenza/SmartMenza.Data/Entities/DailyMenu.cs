using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class DailyMenu
    {
        public int Id { get; set; }

        public DateTime Date { get; set; }

        public string MealType { get; set; } = string.Empty;

        public int MenuId { get; set; }
        public Menu Menu { get; set; } = null!;
    }

    public class DailyMenuConfiguration : IEntityTypeConfiguration<DailyMenu>
    {
        public void Configure(EntityTypeBuilder<DailyMenu> builder)
        {
            builder.ToTable("DailyMenus");
            builder.HasKey(dm => dm.Id);

            builder.Property(dm => dm.Date)
                   .IsRequired();

            builder.Property(dm => dm.MealType)
                   .HasMaxLength(20)
                   .IsRequired();

            builder.HasOne(dm => dm.Menu)
                   .WithMany(m => m.DailyMenus)
                   .HasForeignKey(dm => dm.MenuId)
                   .OnDelete(DeleteBehavior.Restrict);
        }
    }
}

