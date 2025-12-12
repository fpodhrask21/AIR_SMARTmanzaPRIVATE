using Microsoft.EntityFrameworkCore;
using SmartMenza.Data.Entities;

namespace SmartMenza.Data.Static
{
    public static class SeedData
    {
        public static void CreateData(ModelBuilder modelBuilder)
        {
            // ========= ROLES =========
            modelBuilder.Entity<Role>().HasData(
                new Role { Id = 1, Name = "Student" },
                new Role { Id = 2, Name = "Employee" }
            );

            // ========= USERS =========
            modelBuilder.Entity<User>().HasData(
                new User
                {
                    Id = 1,
                    FirstName = "Marko",
                    LastName = "Horvat",
                    Email = "marko.horvat@menza.hr",
                    RoleId = 2
                },
                new User
                {
                    Id = 2,
                    FirstName = "Ivo",
                    LastName = "Ivic",
                    Email = "ivo@menza.hr",
                    RoleId = 2,
                },
                new User
                {
                    Id = 3,
                    FirstName = "Ivan",
                    LastName = "Novak",
                    Email = "ivan@student.hr",
                    RoleId = 1
                },
                new User
                {
                    Id = 4,
                    FirstName = "Petra",
                    LastName = "Tomić",
                    Email = "petra@student.hr",
                    RoleId = 1
                }
            );

            // ========= USER AUTH PROVIDERS =========
            modelBuilder.Entity<UserAuthProvider>().HasData(
                new UserAuthProvider
                {
                    Id = 1,
                    UserId = 1,
                    ProviderName = "Standard",
                    PasswordHash = BCrypt.Net.BCrypt.HashPassword("1234"),
                    CreatedAt = DateTime.Now
                },
                new UserAuthProvider
                {
                    Id = 2,
                    UserId = 2,
                    ProviderName = "Standard",
                    PasswordHash = BCrypt.Net.BCrypt.HashPassword("1234"),
                    CreatedAt = DateTime.Now
                },
                new UserAuthProvider
                {
                    Id = 3,
                    UserId = 3,
                    ProviderName = "Standard",
                    PasswordHash = BCrypt.Net.BCrypt.HashPassword("1234"),
                    CreatedAt = DateTime.Now
                },
                new UserAuthProvider
                {
                    Id = 4,
                    UserId = 4,
                    ProviderName = "Google",
                    ProviderUserId = "google_test_id_123",
                    CreatedAt = DateTime.Now
                }
            );

            // ========= MEALS =========
            modelBuilder.Entity<Meal>().HasData(
                new Meal { Id = 1, Name = "Pileći odrezak", Description = "Sočan pileći odrezak s povrćem", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 2, Name = "Vegetarijanski rižoto", Description = "Kremasti rižoto s povrćem i parmezanom", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 3, Name = "Goveđi gulaš", Description = "Tradicionalni gulaš s domaćim rezancima", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 4, Name = "Miješana salata", Description = "Svježa salata s rajčicom, krastavcima i paprikom", ImageUrl = "", Category = "Prilog" },
                new Meal { Id = 5, Name = "Krumpir prilog", Description = "Kuhani krumpir s maslacem i vlascem", ImageUrl = "", Category = "Prilog" },
                new Meal { Id = 6, Name = "Čokoladni kolač", Description = "Bogati čokoladni kolač s glazurom", ImageUrl = "", Category = "Desert" },
                new Meal { Id = 7, Name = "Pileća juha", Description = "Domaća pileća juha s rezancima", ImageUrl = "", Category = "Juha" }
            );

            // ========= NUTRITIONAL VALUES =========
            modelBuilder.Entity<NutritionalValue>().HasData(
                new NutritionalValue { Id = 1, MealId = 1, Calories = 450, Protein = 35, Fat = 12 },
                new NutritionalValue { Id = 2, MealId = 2, Calories = 380, Protein = 12, Fat = 8 },
                new NutritionalValue { Id = 3, MealId = 3, Calories = 520, Protein = 42, Fat = 18 },
                new NutritionalValue { Id = 4, MealId = 4, Calories = 80, Protein = 3, Fat = 2 },
                new NutritionalValue { Id = 5, MealId = 5, Calories = 180, Protein = 4, Fat = 5 },
                new NutritionalValue { Id = 6, MealId = 6, Calories = 320, Protein = 6, Fat = 15 },
                new NutritionalValue { Id = 7, MealId = 7, Calories = 120, Protein = 8, Fat = 3 }
            );

            // ========= MENUS =========
            modelBuilder.Entity<Menu>().HasData(
                new Menu { Id = 1, CreatorId = 2 },
                new Menu { Id = 2, CreatorId = 1 },
                new Menu { Id = 3, CreatorId = 2 },
                new Menu { Id = 4, CreatorId = 2 }
            );


            // ========= DAILY MENUS =========
            var today = DateTime.Today;

            modelBuilder.Entity<DailyMenu>().HasData(
                new DailyMenu { Id = 1, Date = today, MealType = "Ručak", MenuId = 2 },
                new DailyMenu { Id = 2, Date = today, MealType = "Večera", MenuId = 3 },
                new DailyMenu { Id = 3, Date = today.AddDays(1), MealType = "Večera", MenuId = 1 },
                new DailyMenu { Id = 4, Date = today.AddDays(1), MealType = "Ručak", MenuId = 4 },
                new DailyMenu { Id = 5, Date = today.AddDays(2), MealType = "Ručak", MenuId = 2 },
                new DailyMenu { Id = 6, Date = today.AddDays(2), MealType = "Večera", MenuId = 3 },
                new DailyMenu { Id = 7, Date = today.AddDays(3), MealType = "Večera", MenuId = 1 },
                new DailyMenu { Id = 8, Date = today.AddDays(3), MealType = "Ručak", MenuId = 4 },
                new DailyMenu { Id = 9, Date = today.AddDays(4), MealType = "Večera", MenuId = 1 },
                new DailyMenu { Id = 10, Date = today.AddDays(4), MealType = "Ručak", MenuId = 4 },
                new DailyMenu { Id = 11, Date = today.AddDays(5), MealType = "Ručak", MenuId = 2 },
                new DailyMenu { Id = 12, Date = today.AddDays(5), MealType = "Večera", MenuId = 3 },
                new DailyMenu { Id = 13, Date = today.AddDays(6), MealType = "Večera", MenuId = 1 },
                new DailyMenu { Id = 14, Date = today.AddDays(6), MealType = "Ručak", MenuId = 4 }
            );


            // ========= MENU MEALS =========
            modelBuilder.Entity<MenuMeal>().HasData(
                new MenuMeal { Id = 1, MenuId = 1, MealId = 7 },
                new MenuMeal { Id = 2, MenuId = 1, MealId = 4 },

                new MenuMeal { Id = 3, MenuId = 2, MealId = 1 },
                new MenuMeal { Id = 4, MenuId = 2, MealId = 5 },
                new MenuMeal { Id = 5, MenuId = 2, MealId = 4 },
                new MenuMeal { Id = 6, MenuId = 2, MealId = 6 },

                new MenuMeal { Id = 7, MenuId = 3, MealId = 2 },
                new MenuMeal { Id = 8, MenuId = 3, MealId = 4 },

                new MenuMeal { Id = 9, MenuId = 4, MealId = 3 },
                new MenuMeal { Id = 10, MenuId = 4, MealId = 5 },
                new MenuMeal { Id = 11, MenuId = 4, MealId = 6 }
            );

            // ========= NUTRITION GOALS =========
            modelBuilder.Entity<NutritionGoal>().HasData(
                new NutritionGoal { Id = 1, UserId = 1, DailyCalories = 2500, DailyProtein = 120, DailyFat = 70 },
                new NutritionGoal { Id = 2, UserId = 2, DailyCalories = 2000, DailyProtein = 80, DailyFat = 60 }
            );

            // ========= REVIEWS =========
            modelBuilder.Entity<Review>().HasData(
                new Review { Id = 1, UserId = 1, MealId = 1, Rating = 5, IsHidden = false, Comment = "Odličan pileći odrezak, very juicy!", Date = today.AddDays(-2) },
                new Review { Id = 2, UserId = 2, MealId = 2, Rating = 4, IsHidden = false, Comment = "Dobar rižoto, moglo bi biti više sira.", Date = today.AddDays(-1) },
                new Review { Id = 3, UserId = 1, MealId = 3, Rating = 5, IsHidden = false, Comment = "Najbolji gulaš u menzi!", Date = today.AddDays(-3) },
                new Review { Id = 4, UserId = 2, MealId = 6, Rating = 2, IsHidden = false, Comment = "Čokoladni kolač je savršen!", Date = today.AddDays(-3) },
                new Review { Id = 5, UserId = 2, MealId = 1, Rating = 3, IsHidden = false, Comment = "Odličan pileći odrezak, very juicy!", Date = today.AddDays(-4) },
                new Review { Id = 6, UserId = 1, MealId = 2, Rating = 1, IsHidden = false, Comment = "Dobar rižoto, moglo bi biti više sira.", Date = today.AddDays(-5) },
                new Review { Id = 7, UserId = 2, MealId = 3, Rating = 5, IsHidden = false, Comment = "Najbolji gulaš u menzi!", Date = today.AddDays(-6) },
                new Review { Id = 8, UserId = 1, MealId = 6, Rating = 3, IsHidden = false, Comment = "Čokoladni kolač je savršen!", Date = today.AddDays(-7) }
            );

            // ========= REVIEW REPORTS =========
            modelBuilder.Entity<ReviewReport>().HasData(
                new ReviewReport
                {
                    Id = 1,
                    ReporterUserId = 3,
                    ReviewId = 4,
                    Reason = "Uvredljiv komentar"
                }
            );

        }
    }
}
