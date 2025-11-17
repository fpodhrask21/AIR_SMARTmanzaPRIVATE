using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using SmartMenza.Data.Entities;

public class User
{
    public int Id { get; set; }
    public string FirstName { get; set; } = string.Empty;
    public string LastName { get; set; } = string.Empty;
    public string Email { get; set; } = string.Empty;
    public string PasswordHash { get; set; } = string.Empty;
    public string LoginType { get; set; } = string.Empty; // "Email" ili "Google"

    public string? GoogleId { get; set; }

    public int RoleId { get; set; }
    public Role Role { get; set; } = null!;

    public ICollection<NutritionGoal> NutritionGoals { get; set; } = new List<NutritionGoal>();
    public ICollection<Review> Reviews { get; set; } = new List<Review>();
    public ICollection<Menu> CreatedMenus { get; set; } = new List<Menu>();
}

public class UserConfiguration : IEntityTypeConfiguration<User>
{
    public void Configure(EntityTypeBuilder<User> builder)
    {
        builder.ToTable("Users");
        builder.HasKey(u => u.Id);

        builder.Property(u => u.FirstName)
               .HasMaxLength(50)
               .IsRequired();

        builder.Property(u => u.LastName)
               .HasMaxLength(50)
               .IsRequired();

        builder.Property(u => u.Email)
               .HasMaxLength(100)
               .IsRequired();

        builder.HasIndex(u => u.Email)
               .IsUnique();

        builder.Property(u => u.PasswordHash)
               .HasMaxLength(100)
               .IsRequired();

        builder.Property(u => u.LoginType)
               .HasMaxLength(20);

        // Relacija: User -> Reviews
        builder.HasMany(u => u.Reviews)
               .WithOne(r => r.User)
               .HasForeignKey(r => r.UserId)
               .OnDelete(DeleteBehavior.Cascade);

        // Relacija: User -> NutritionGoals
        builder.HasMany(u => u.NutritionGoals)
               .WithOne(ng => ng.User)
               .HasForeignKey(ng => ng.UserId)
               .OnDelete(DeleteBehavior.Cascade);

        // Relacija: User -> CreatedMenus
        builder.HasMany(u => u.CreatedMenus)
               .WithOne(m => m.Creator)
               .HasForeignKey(m => m.CreatorId)
               .OnDelete(DeleteBehavior.Restrict);
    }
}