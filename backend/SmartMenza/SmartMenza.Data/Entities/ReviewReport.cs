using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;

namespace SmartMenza.Data.Entities
{
    public class ReviewReport
    {
        public int Id { get; set; }
        public string Reason { get; set; } = string.Empty;
        public DateTime CreatedAt { get; set; } = DateTime.UtcNow;

        // User who reported the review
        public int ReporterUserId { get; set; }
        public User ReporterUser { get; set; } = null!;

        // Review that is being reported
        public int ReviewId { get; set; }
        public Review Review { get; set; } = null!;

        public bool IsResolved { get; set; } = false;
    }

    public class ReviewReportConfiguration : IEntityTypeConfiguration<ReviewReport>
    {
        public void Configure(EntityTypeBuilder<ReviewReport> builder)
        {
            builder.ToTable("ReviewReports");
            builder.HasKey(r => r.Id);

            builder.Property(r => r.Reason)
                   .HasMaxLength(500)
                   .IsRequired();

            builder.Property(r => r.CreatedAt)
                   .IsRequired();

            builder.HasOne(r => r.ReporterUser)
                   .WithMany()                 // optional: WithMany(u => u.ReviewReports) if you want collection
                   .HasForeignKey(r => r.ReporterUserId)
                   .OnDelete(DeleteBehavior.Restrict);

            builder.HasOne(r => r.Review)
                   .WithMany()                 // reports aren’t tracked on review side
                   .HasForeignKey(r => r.ReviewId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }
}
