using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class NutritionalValue
    {
        public int Id { get; set; }
        public double Calories { get; set; }
        public double Protein { get; set; }
        public double Fat { get; set; }
        public double Carbs { get; set; }
        public double Salt { get; set; }
        public double Sugar { get; set; }

        public int MealId { get; set; }
        public Meal Meal { get; set; } = null!;
    }

    public class NutritionalValueConfiguration : IEntityTypeConfiguration<NutritionalValue>
    {
        public void Configure(EntityTypeBuilder<NutritionalValue> builder)
        {
            builder.ToTable("NutritionalValues");
            builder.HasKey(nv => nv.Id);

            builder.Property(nv => nv.Calories)
                   .IsRequired();

            builder.Property(nv => nv.Protein)
                   .IsRequired();

            builder.Property(nv => nv.Fat)
                   .IsRequired();

            builder.Property(nv => nv.Carbs).IsRequired();
            builder.Property(nv => nv.Salt).IsRequired();
            builder.Property(nv => nv.Sugar).IsRequired();

        }
    }
}
