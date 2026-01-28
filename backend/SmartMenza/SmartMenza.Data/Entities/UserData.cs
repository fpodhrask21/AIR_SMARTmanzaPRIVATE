using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using SmartMenza.Business.Enums;

namespace SmartMenza.Data.Entities
{
    public class UserData
    {
        public int UserId { get; set; }
        public double Height { get; set; }
        public double Weight { get; set; }
        public int Age { get; set; }
        public double WeightGoal { get; set; }
        public Sex Sex { get; set; }
        public ActivityLevel ActivityLevel { get; set; }

        public User User { get; set; } = null!;
    }

    public class UserDataConfiguration : IEntityTypeConfiguration<UserData>
    {
        public void Configure(EntityTypeBuilder<UserData> builder)
        {
            builder.ToTable("UserData");

            builder.HasKey(ud => ud.UserId);

            builder.Property(ud => ud.Height).IsRequired();
            builder.Property(ud => ud.Weight).IsRequired();
            builder.Property(ud => ud.Age).IsRequired();
            builder.Property(ud => ud.WeightGoal).IsRequired();

            builder.Property(ud => ud.Sex)
                .HasMaxLength(1)
                .IsRequired();

            builder.Property(ud => ud.ActivityLevel)
                .HasConversion<int>()
                .IsRequired();

            builder.HasOne(ud => ud.User)
                   .WithOne(u => u.UserData)
                   .HasForeignKey<UserData>(ud => ud.UserId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }
}
