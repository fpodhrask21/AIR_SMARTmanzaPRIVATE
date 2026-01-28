using Microsoft.EntityFrameworkCore;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Static;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data
{
    public class SmartMenzaContext : DbContext
    {
        public SmartMenzaContext(DbContextOptions<SmartMenzaContext> options) : base(options)
        {
        }

        public DbSet<User> Users { get; set; }
        public DbSet<Meal> Meals { get; set; }
        public DbSet<Menu> Menus { get; set; }
        public DbSet<DailyMenu> DailyMenus { get; set; }
        public DbSet<NutritionalValue> NutritionalValues { get; set; }
        public DbSet<NutritionGoal> NutritionGoals { get; set; }
        public DbSet<Review> Reviews { get; set; }
        public DbSet<MenuMeal> MenuMeals { get; set; } //treba ili ne treba?
        public DbSet<Role> Roles { get; set; }
        public DbSet<UserAuthProvider> UserAuthProviders { get; set; }
        public DbSet<ReviewReport> ReviewReports { get; set; }
        public DbSet<FavoriteMeal> FavoriteMeals { get; set; }
        public DbSet <UserData> UserDatas { get; set; }


        protected override void OnModelCreating(ModelBuilder modelBuilder)
        {
            base.OnModelCreating(modelBuilder);
            modelBuilder.ApplyConfigurationsFromAssembly(Assembly.GetExecutingAssembly());

            SeedData.CreateData(modelBuilder);
        }
    }
}
