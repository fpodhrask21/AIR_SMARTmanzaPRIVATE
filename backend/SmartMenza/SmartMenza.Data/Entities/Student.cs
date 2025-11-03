using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Student
    {
        public int Id { get; set; }
        public required string FirstName { get; set; } 
        public required string LastName { get; set; }
        public required string Email { get; set; }
        public required string PasswordHash { get; set; }
        public required string LoginType { get; set; }

        public ICollection<NutritionGoal> NutritionGoals { get; set; } = new List<NutritionGoal>();
        public ICollection<Review> Reviews { get; set; } = new List<Review>();

    }

    public class StudentConfiguration : IEntityTypeConfiguration<Student>
    {
        public void Configure(EntityTypeBuilder<Student> builder)
        {
            builder.ToTable("Students");
            builder.HasKey(s => s.Id);

            builder.Property(s => s.FirstName)
                   .HasMaxLength(50)
                   .IsRequired();

            builder.Property(s => s.LastName)
                   .HasMaxLength(50)
                   .IsRequired();

            builder.Property(s => s.Email)
                   .HasMaxLength(100)
                   .IsRequired();

            builder.Property(s => s.PasswordHash)
                   .HasMaxLength(100)
                   .IsRequired();

            builder.Property(s => s.LoginType)
                   .HasMaxLength(20);

            builder.HasMany(s => s.Reviews)
                   .WithOne(r => r.Student)
                   .HasForeignKey(r => r.StudentId)
                   .OnDelete(DeleteBehavior.Cascade);

            builder.HasMany(s => s.NutritionGoals)
                   .WithOne(g => g.Student)
                   .HasForeignKey(g => g.StudentId)
                   .OnDelete(DeleteBehavior.Cascade);
        }
    }
}
