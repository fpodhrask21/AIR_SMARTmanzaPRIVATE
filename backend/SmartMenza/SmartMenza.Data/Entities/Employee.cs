using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Employee
    {
        public int Id { get; set; }
        public required string FirstName { get; set; }
        public required string LastName { get; set; }
        public required string Email { get; set; }
        public required string PasswordHash { get; set; }
        
        public ICollection<Menu> Menus { get; set; } = new List<Menu>();
    }

    public class EmployeeConfiguration : IEntityTypeConfiguration<Employee>
    {
        public void Configure(EntityTypeBuilder<Employee> builder)
        {
            builder.ToTable("Employees");
            builder.HasKey(e => e.Id);

            builder.Property(e => e.FirstName)
                   .HasMaxLength(50)
                   .IsRequired();

            builder.Property(e => e.LastName)
                   .HasMaxLength(50)
                   .IsRequired();

            builder.Property(e => e.Email)
                   .HasMaxLength(100)
                   .IsRequired();

            builder.Property(e => e.PasswordHash)
                   .HasMaxLength(100)
                   .IsRequired();

            builder.HasMany(e => e.Menus)
                   .WithOne(m => m.Employee)
                   .HasForeignKey(m => m.EmployeeId)
                   .OnDelete(DeleteBehavior.Restrict);
        }
    }
}
