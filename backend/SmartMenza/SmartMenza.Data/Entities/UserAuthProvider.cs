using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;

namespace SmartMenza.Data.Entities
{
    public class UserAuthProvider
    {
        public int Id { get; set; }
        public int UserId { get; set; }
        public User User { get; set; } = null!;

        public string ProviderName { get; set; } = string.Empty; // "Standard", "Google", "Apple"
        public string? ProviderUserId { get; set; } // GoogleId, AppleId, null za standard
        public string? PasswordHash { get; set; } 

        public DateTime CreatedAt { get; set; }
        public DateTime? LastUsedAt { get; set; }
    }

    public class UserAuthProviderConfiguration : IEntityTypeConfiguration<UserAuthProvider>
    {
        public void Configure(EntityTypeBuilder<UserAuthProvider> builder)
        {
            builder.ToTable("UserAuthProviders");
            builder.HasKey(uap => uap.Id);

            builder.Property(uap => uap.ProviderName)
                .HasMaxLength(50)
                .IsRequired();

            builder.Property(uap => uap.ProviderUserId)
                .HasMaxLength(255);

            builder.Property(uap => uap.PasswordHash)
                .HasMaxLength(255);

            builder.HasIndex(uap => new { uap.UserId, uap.ProviderName })
                .IsUnique();

            builder.HasOne(uap => uap.User)
                .WithMany(u => u.AuthProviders)
                .HasForeignKey(uap => uap.UserId)
                .OnDelete(DeleteBehavior.Cascade);
        }
    }
}