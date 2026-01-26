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
                new Role { Id = 2, Name = "Employee" },
                new Role { Id = 3, Name = "Admin" }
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
                },
                new User
                {
                    Id = 5,
                    FirstName = "Admin",
                    LastName = "1",
                    Email = "admin@menza.hr",
                    RoleId = 3
                }
            );

            // ========= USER AUTH PROVIDERS =========
            modelBuilder.Entity<UserAuthProvider>().HasData(
                new UserAuthProvider
                {
                    Id = 1,
                    UserId = 1,
                    ProviderName = "Standard",
                    PasswordHash = BCrypt.Net.BCrypt.HashPassword("123456"),
                    CreatedAt = DateTime.Now
                },
                new UserAuthProvider
                {
                    Id = 2,
                    UserId = 2,
                    ProviderName = "Standard",
                    PasswordHash = BCrypt.Net.BCrypt.HashPassword("123456"),
                    CreatedAt = DateTime.Now
                },
                new UserAuthProvider
                {
                    Id = 3,
                    UserId = 3,
                    ProviderName = "Standard",
                    PasswordHash = BCrypt.Net.BCrypt.HashPassword("123456"),
                    CreatedAt = DateTime.Now
                },
                new UserAuthProvider
                {
                    Id = 4,
                    UserId = 4,
                    ProviderName = "Google",
                    ProviderUserId = "google_test_id_123",
                    CreatedAt = DateTime.Now
                },
                new UserAuthProvider
                {
                    Id = 5,
                    UserId = 5,
                    ProviderName = "Standard",
                    PasswordHash = BCrypt.Net.BCrypt.HashPassword("123456"),
                    CreatedAt = DateTime.Now
                }
            );

            // ========= MEALS (ORDERED) =========
            modelBuilder.Entity<Meal>().HasData(

                // Juha
                new Meal { Id = 7, Name = "Pileća juha", Description = "Domaća pileća juha s rezancima", ImageUrl = "", Category = "Juha" },
                new Meal { Id = 8, Name = "Juha od povrća", Description = "Juha s raznim povrćem", ImageUrl = "", Category = "Juha" },
                new Meal { Id = 9, Name = "Juha od kostiju", Description = "Klasična juha od kokošjih kostiju", ImageUrl = "", Category = "Juha" },
                new Meal { Id = 13, Name = "Rajčica juha", Description = "Krem juha od rajčice", ImageUrl = "", Category = "Juha" },

                // Glavno jelo
                new Meal { Id = 1, Name = "Pileći file", Description = "Sočan pileći odrezak s povrćem", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 2, Name = "Vegetarijanski rižoto", Description = "Kremasti rižoto s povrćem i parmezanom", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 3, Name = "Goveđi gulaš", Description = "Tradicionalni gulaš s domaćim rezancima", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 10, Name = "Špikana junetina", Description = "Špikana junetina u umaku", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 14, Name = "Teleći odrezak", Description = "Teleći odrezak u umaku", ImageUrl = "", Category = "Glavno jelo" },
                new Meal { Id = 18, Name = "Riblji file", Description = "Pohani oslić", ImageUrl = "", Category = "Glavno jelo" },

                // Prilog
                new Meal { Id = 5, Name = "Krumpir", Description = "Kuhani krumpir s maslacem i vlascem", ImageUrl = "", Category = "Prilog" },
                new Meal { Id = 11, Name = "Njoki", Description = "Obični njoki", ImageUrl = "", Category = "Prilog" },
                new Meal { Id = 15, Name = "Riža", Description = "Kuhana bijela riža", ImageUrl = "", Category = "Prilog" },
                new Meal { Id = 19, Name = "Pomfrit", Description = "Hrskavi pomfrit", ImageUrl = "", Category = "Prilog" },

                // Salata
                new Meal { Id = 4, Name = "Miješana salata", Description = "Svježa salata s rajčicom, krastavcima i paprikom", ImageUrl = "", Category = "Salata" },
                new Meal { Id = 12, Name = "Zelena salata", Description = "Zelene salata", ImageUrl = "", Category = "Salata" },
                new Meal { Id = 16, Name = "Kupus salata", Description = "Svježa salata od kupusa", ImageUrl = "", Category = "Salata" },

                // Desert
                new Meal { Id = 6, Name = "Čokoladni kolač", Description = "Bogati čokoladni kolač s glazurom", ImageUrl = "", Category = "Desert" },
                new Meal { Id = 17, Name = "Palačinke", Description = "Palačinke s čokoladom", ImageUrl = "", Category = "Desert" }
            );


            // ========= NUTRITIONAL VALUES =========
            modelBuilder.Entity<NutritionalValue>().HasData(

                // Glavna jela
                new NutritionalValue { Id = 1, MealId = 1, Calories = 450, Protein = 35, Fat = 12 }, // Pileći file
                new NutritionalValue { Id = 2, MealId = 2, Calories = 380, Protein = 12, Fat = 8 },  // Vegetarijanski rižoto
                new NutritionalValue { Id = 3, MealId = 3, Calories = 520, Protein = 42, Fat = 18 }, // Goveđi gulaš
                new NutritionalValue { Id = 10, MealId = 10, Calories = 560, Protein = 40, Fat = 22 }, // Špikana junetina
                new NutritionalValue { Id = 14, MealId = 14, Calories = 490, Protein = 38, Fat = 15 }, // Teleći odrezak
                new NutritionalValue { Id = 18, MealId = 18, Calories = 460, Protein = 34, Fat = 20 }, // Riblji file (pohani)

                // Juhe
                new NutritionalValue { Id = 7, MealId = 7, Calories = 120, Protein = 8, Fat = 3 },   // Pileća juha
                new NutritionalValue { Id = 8, MealId = 8, Calories = 90, Protein = 4, Fat = 2 },   // Juha od povrća
                new NutritionalValue { Id = 9, MealId = 9, Calories = 140, Protein = 9, Fat = 4 },  // Juha od kostiju
                new NutritionalValue { Id = 13, MealId = 13, Calories = 110, Protein = 4, Fat = 3 }, // Rajčica juha

                // Prilozi
                new NutritionalValue { Id = 5, MealId = 5, Calories = 180, Protein = 4, Fat = 5 },   // Krumpir
                new NutritionalValue { Id = 11, MealId = 11, Calories = 260, Protein = 7, Fat = 6 }, // Njoki
                new NutritionalValue { Id = 15, MealId = 15, Calories = 210, Protein = 5, Fat = 2 }, // Riža
                new NutritionalValue { Id = 19, MealId = 19, Calories = 320, Protein = 5, Fat = 15 }, // Pomfrit

                // Salate
                new NutritionalValue { Id = 4, MealId = 4, Calories = 80, Protein = 3, Fat = 2 },    // Miješana salata
                new NutritionalValue { Id = 12, MealId = 12, Calories = 60, Protein = 2, Fat = 1 },  // Zelena salata
                new NutritionalValue { Id = 16, MealId = 16, Calories = 70, Protein = 2, Fat = 1 },  // Kupus salata

                // Deserti
                new NutritionalValue { Id = 6, MealId = 6, Calories = 320, Protein = 6, Fat = 15 },  // Čokoladni kolač
                new NutritionalValue { Id = 17, MealId = 17, Calories = 340, Protein = 7, Fat = 14 } // Palačinke
            );


            // ========= MENUS =========
            modelBuilder.Entity<Menu>().HasData(
                new Menu { Id = 1, CreatorId = 2 },
                new Menu { Id = 2, CreatorId = 1 },
                new Menu { Id = 3, CreatorId = 2 },
                new Menu { Id = 4, CreatorId = 2 },
                new Menu { Id = 5, CreatorId = 1 },
                new Menu { Id = 6, CreatorId = 2 },
                new Menu { Id = 7, CreatorId = 1 },
                new Menu { Id = 8, CreatorId = 2 },
                new Menu { Id = 9, CreatorId = 2 },
                new Menu { Id = 10, CreatorId = 1 }
            );


            // ========= DAILY MENUS =========
            var today = DateTime.Today;

            modelBuilder.Entity<DailyMenu>().HasData(
                new DailyMenu { Id = 1, Date = today, MealType = "Ručak", MenuId = 1 },
                new DailyMenu { Id = 2, Date = today, MealType = "Večera", MenuId = 3 },
                new DailyMenu { Id = 3, Date = today.AddDays(1), MealType = "Večera", MenuId = 3 },
                new DailyMenu { Id = 4, Date = today.AddDays(1), MealType = "Ručak", MenuId = 2 },
                new DailyMenu { Id = 5, Date = today.AddDays(2), MealType = "Ručak", MenuId = 5 },
                new DailyMenu { Id = 6, Date = today.AddDays(2), MealType = "Večera", MenuId = 4 },
                new DailyMenu { Id = 7, Date = today.AddDays(3), MealType = "Večera", MenuId = 6 },
                new DailyMenu { Id = 8, Date = today.AddDays(3), MealType = "Ručak", MenuId = 5 },
                new DailyMenu { Id = 9, Date = today.AddDays(4), MealType = "Večera", MenuId = 7 },
                new DailyMenu { Id = 10, Date = today.AddDays(4), MealType = "Ručak", MenuId = 1 },
                new DailyMenu { Id = 11, Date = today.AddDays(5), MealType = "Ručak", MenuId = 2 },
                new DailyMenu { Id = 12, Date = today.AddDays(5), MealType = "Večera", MenuId = 9 },
                new DailyMenu { Id = 13, Date = today.AddDays(6), MealType = "Večera", MenuId = 10 },
                new DailyMenu { Id = 14, Date = today.AddDays(6), MealType = "Ručak", MenuId = 5 },
                new DailyMenu { Id = 15, Date = today.AddDays(6), MealType = "Ručak", MenuId = 8 }
            );

            // ========= MENU MEALS =========
            modelBuilder.Entity<MenuMeal>().HasData(

                new MenuMeal { Id = 1, MenuId = 1, MealId = 7 },
                new MenuMeal { Id = 2, MenuId = 1, MealId = 1 },
                new MenuMeal { Id = 3, MenuId = 1, MealId = 5 },
                new MenuMeal { Id = 4, MenuId = 1, MealId = 4 },
                new MenuMeal { Id = 5, MenuId = 1, MealId = 6 },

                new MenuMeal { Id = 6, MenuId = 2, MealId = 8 },
                new MenuMeal { Id = 7, MenuId = 2, MealId = 2 },
                new MenuMeal { Id = 8, MenuId = 2, MealId = 11 },
                new MenuMeal { Id = 9, MenuId = 2, MealId = 12 },
                new MenuMeal { Id = 10, MenuId = 2, MealId = 6 },

                new MenuMeal { Id = 11, MenuId = 3, MealId = 9 },
                new MenuMeal { Id = 12, MenuId = 3, MealId = 3 },
                new MenuMeal { Id = 13, MenuId = 3, MealId = 5 },

                new MenuMeal { Id = 14, MenuId = 4, MealId = 10 },
                new MenuMeal { Id = 15, MenuId = 4, MealId = 11 },
                new MenuMeal { Id = 16, MenuId = 4, MealId = 6 },

                new MenuMeal { Id = 17, MenuId = 5, MealId = 13 },
                new MenuMeal { Id = 18, MenuId = 5, MealId = 14 },
                new MenuMeal { Id = 19, MenuId = 5, MealId = 15 },
                new MenuMeal { Id = 20, MenuId = 5, MealId = 16 },
                new MenuMeal { Id = 21, MenuId = 5, MealId = 17 },

                new MenuMeal { Id = 22, MenuId = 6, MealId = 8 },
                new MenuMeal { Id = 23, MenuId = 6, MealId = 18 },
                new MenuMeal { Id = 24, MenuId = 6, MealId = 19 },

                new MenuMeal { Id = 25, MenuId = 7, MealId = 13 },
                new MenuMeal { Id = 26, MenuId = 7, MealId = 2 },
                new MenuMeal { Id = 27, MenuId = 7, MealId = 15 },
                new MenuMeal { Id = 28, MenuId = 7, MealId = 12 },

                new MenuMeal { Id = 29, MenuId = 8, MealId = 7 },
                new MenuMeal { Id = 30, MenuId = 8, MealId = 3 },
                new MenuMeal { Id = 31, MenuId = 8, MealId = 11 },
                new MenuMeal { Id = 32, MenuId = 8, MealId = 4 },
                new MenuMeal { Id = 33, MenuId = 8, MealId = 17 },

                new MenuMeal { Id = 34, MenuId = 9, MealId = 1 },
                new MenuMeal { Id = 35, MenuId = 9, MealId = 5 },
                new MenuMeal { Id = 36, MenuId = 9, MealId = 12 },

                new MenuMeal { Id = 37, MenuId = 10, MealId = 2 },
                new MenuMeal { Id = 38, MenuId = 10, MealId = 15 },
                new MenuMeal { Id = 39, MenuId = 10, MealId = 17 }
             );


            // ========= NUTRITION GOALS =========
            modelBuilder.Entity<NutritionGoal>().HasData(
                new NutritionGoal { Id = 1, UserId = 1, DailyCalories = 2500, DailyProtein = 120, DailyFat = 70 },
                new NutritionGoal { Id = 2, UserId = 2, DailyCalories = 2000, DailyProtein = 80, DailyFat = 60 }
            );

            // ========= REVIEWS =========
            modelBuilder.Entity<Review>().HasData(
                new Review { Id = 1, UserId = 3, MealId = 1, Rating = 5, IsHidden = false, Comment = "Odličan pileći odrezak, very juicy!", Date = today.AddDays(-2) },
                new Review { Id = 2, UserId = 3, MealId = 2, Rating = 4, IsHidden = false, Comment = "Dobar rižoto, moglo bi biti više sira.", Date = today.AddDays(-1) },
                new Review { Id = 3, UserId = 3, MealId = 3, Rating = 5, IsHidden = false, Comment = "Najbolji gulaš u menzi!", Date = today.AddDays(-3) },
                new Review { Id = 4, UserId = 3, MealId = 6, Rating = 2, IsHidden = false, Comment = "Čokoladni kolač je savršen!", Date = today.AddDays(-3) },
                new Review { Id = 5, UserId = 4, MealId = 1, Rating = 3, IsHidden = false, Comment = "Odličan pileći odrezak, very juicy!", Date = today.AddDays(-4) },
                new Review { Id = 6, UserId = 4, MealId = 2, Rating = 1, IsHidden = false, Comment = "Dobar rižoto, moglo bi biti više sira.", Date = today.AddDays(-5) },
                new Review { Id = 7, UserId = 4, MealId = 3, Rating = 5, IsHidden = false, Comment = "Najbolji gulaš u menzi!", Date = today.AddDays(-6) },
                new Review { Id = 8, UserId = 4, MealId = 6, Rating = 3, IsHidden = false, Comment = "Čokoladni kolač je savršen!", Date = today.AddDays(-7) },
                
                new Review { Id = 9, UserId = 3, MealId = 4, Rating = 5, IsHidden = false, Comment = "test", Date = today.AddDays(-2) },
                new Review { Id = 10, UserId = 3, MealId = 5, Rating = 4, IsHidden = false, Comment = "test", Date = today.AddDays(-1) },
                new Review { Id = 11, UserId = 3, MealId = 7, Rating = 5, IsHidden = false, Comment = "test", Date = today.AddDays(-3) },
                new Review { Id = 12, UserId = 3, MealId = 8, Rating = 2, IsHidden = false, Comment = "test", Date = today.AddDays(-3) },
                new Review { Id = 13, UserId = 4, MealId = 4, Rating = 3, IsHidden = false, Comment = "test", Date = today.AddDays(-4) },
                new Review { Id = 14, UserId = 4, MealId = 5, Rating = 1, IsHidden = false, Comment = "test", Date = today.AddDays(-5) },
                new Review { Id = 15, UserId = 4, MealId = 7, Rating = 5, IsHidden = false, Comment = "test", Date = today.AddDays(-6) },
                new Review { Id = 16, UserId = 4, MealId = 8, Rating = 3, IsHidden = false, Comment = "test", Date = today.AddDays(-7) }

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
