using Microsoft.EntityFrameworkCore;
using SmartMenza.Data.Entities;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection.Emit;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Static
{
    public class SeedData
    {
        public static void CreateData(ModelBuilder modelBuilder)
        {
            // Zaposlenici
            modelBuilder.Entity<Employee>().HasData(
                new Employee
                {
                    Id = 1,
                    FirstName = "Marko",
                    LastName = "Horvat",
                    Email = "test1@menza.hr",
                    PasswordHash = "test1"
                },
                new Employee
                {
                    Id = 2,
                    FirstName = "Ana",
                    LastName = "Kovač",
                    Email = "test2@menza.hr",
                    PasswordHash = "test2"
                }
            );

            // Studenti
            modelBuilder.Entity<Student>().HasData(
                new Student
                {
                    Id = 1,
                    FirstName = "Ivo",
                    LastName = "Ivić",
                    Email = "ivo.ivic@student.hr",
                    PasswordHash = "test",
                    LoginType = "Email"
                },
                new Student
                {
                    Id = 2,
                    FirstName = "Petra",
                    LastName = "Tomić",
                    Email = "petra.tomic@student.hr",
                    PasswordHash = "test",
                    LoginType = "Email"
                },
                new Student
                {
                    Id = 3,
                    FirstName = "Luka",
                    LastName = "Babić",
                    Email = "luka.babic@student.hr",
                    PasswordHash = "test",
                    LoginType = "Email"
                }
            );

            // Jela
            modelBuilder.Entity<Meal>().HasData(
                // Glavna jela
                new Meal
                {
                    Id = 1,
                    Name = "Pileći odrezak",
                    Description = "Sočan pileći odrezak s povrćem",
                    ImageUrl = "https://example.com/images/pileci-odrezak.jpg",
                    Category = "Glavno jelo"
                },
                new Meal
                {
                    Id = 2,
                    Name = "Vegetarijanski rižoto",
                    Description = "Kremasti rižoto s povrćem i parmezanom",
                    ImageUrl = "https://example.com/images/rizoto.jpg",
                    Category = "Glavno jelo"
                },
                new Meal
                {
                    Id = 3,
                    Name = "Goveđi gulaš",
                    Description = "Tradicionalni gulaš s domaćim rezancima",
                    ImageUrl = "https://example.com/images/gulas.jpg",
                    Category = "Glavno jelo"
                },
                // Prilozi
                new Meal
                {
                    Id = 4,
                    Name = "Miješana salata",
                    Description = "Svježa salata s rajčicom, krastavcima i paprikom",
                    ImageUrl = "https://example.com/images/salata.jpg",
                    Category = "Prilog"
                },
                new Meal
                {
                    Id = 5,
                    Name = "Krumpir prilog",
                    Description = "Kuhani krumpir s maslacem i vlascem",
                    ImageUrl = "https://example.com/images/krumpir.jpg",
                    Category = "Prilog"
                },
                // Deserti
                new Meal
                {
                    Id = 6,
                    Name = "Čokoladni kolač",
                    Description = "Bogati čokoladni kolač s glazurom",
                    ImageUrl = "https://example.com/images/kolac.jpg",
                    Category = "Desert"
                },
                // Juhe
                new Meal
                {
                    Id = 7,
                    Name = "Pileća juha",
                    Description = "Domaća pileća juha s rezancima",
                    ImageUrl = "https://example.com/images/juha.jpg",
                    Category = "Juha"
                }
            );

            // Nutritivne vrijednosti
            modelBuilder.Entity<NutritionalValue>().HasData(
                new NutritionalValue { Id = 1, MealId = 1, Calories = 450, Protein = 35, Fat = 12 },
                new NutritionalValue { Id = 2, MealId = 2, Calories = 380, Protein = 12, Fat = 8 },
                new NutritionalValue { Id = 3, MealId = 3, Calories = 520, Protein = 42, Fat = 18 },
                new NutritionalValue { Id = 4, MealId = 4, Calories = 80, Protein = 3, Fat = 2 },
                new NutritionalValue { Id = 5, MealId = 5, Calories = 180, Protein = 4, Fat = 5 },
                new NutritionalValue { Id = 6, MealId = 6, Calories = 320, Protein = 6, Fat = 15 },
                new NutritionalValue { Id = 7, MealId = 7, Calories = 120, Protein = 8, Fat = 3 }
            );

            // Meniji
            var today = DateTime.Today;
            modelBuilder.Entity<Menu>().HasData(
                // Današnji meni
                new Menu
                {
                    Id = 1,
                    Date = today,
                    MealType = "Doručak",
                    EmployeeId = 1
                },
                new Menu
                {
                    Id = 2,
                    Date = today,
                    MealType = "Ručak",
                    EmployeeId = 1
                },
                new Menu
                {
                    Id = 3,
                    Date = today,
                    MealType = "Večera",
                    EmployeeId = 2
                },
                // Sutrašnji meni
                new Menu
                {
                    Id = 4,
                    Date = today.AddDays(1),
                    MealType = "Ručak",
                    EmployeeId = 2
                }
            );

            // Veze između menija i jela
            modelBuilder.Entity<MenuMeal>().HasData(
                // Današnji doručak (meni ID 1)
                new MenuMeal { Id = 1, MenuId = 1, MealId = 7 }, // Juha
                new MenuMeal { Id = 2, MenuId = 1, MealId = 4 }, // Salata

                // Današnji ručak (meni ID 2)
                new MenuMeal { Id = 3, MenuId = 2, MealId = 1 }, // Pileći odrezak
                new MenuMeal { Id = 4, MenuId = 2, MealId = 5 }, // Krumpir prilog
                new MenuMeal { Id = 5, MenuId = 2, MealId = 4 }, // Salata
                new MenuMeal { Id = 6, MenuId = 2, MealId = 6 }, // Desert

                // Današnja večera (meni ID 3)
                new MenuMeal { Id = 7, MenuId = 3, MealId = 2 }, // Vegetarijanski rižoto
                new MenuMeal { Id = 8, MenuId = 3, MealId = 4 }, // Salata

                // Sutrašnji ručak (meni ID 4)
                new MenuMeal { Id = 9, MenuId = 4, MealId = 3 }, // Goveđi gulaš
                new MenuMeal { Id = 10, MenuId = 4, MealId = 5 }, // Krumpir prilog
                new MenuMeal { Id = 11, MenuId = 4, MealId = 6 }  // Desert
            );

            // Prehrambeni ciljevi
            modelBuilder.Entity<NutritionGoal>().HasData(
                new NutritionGoal
                {
                    Id = 1,
                    StudentId = 1,
                    DailyCalories = 2500,
                    DailyProtein = 120,
                    DailyFat = 70
                },
                new NutritionGoal
                {
                    Id = 2,
                    StudentId = 2,
                    DailyCalories = 2000,
                    DailyProtein = 80,
                    DailyFat = 60
                },
                new NutritionGoal
                {
                    Id = 3,
                    StudentId = 3,
                    DailyCalories = 2800,
                    DailyProtein = 150,
                    DailyFat = 80
                }
            );

            // Ocjene i komentari
            modelBuilder.Entity<Review>().HasData(
                new Review
                {
                    Id = 1,
                    StudentId = 1,
                    MealId = 1,
                    Rating = 5,
                    Comment = "Odličan pileći odrezak, very juicy!",
                    Date = today.AddDays(-2)
                },
                new Review
                {
                    Id = 2,
                    StudentId = 2,
                    MealId = 2,
                    Rating = 4,
                    Comment = "Dobar rižoto, moglo bi biti više sira.",
                    Date = today.AddDays(-1)
                },
                new Review
                {
                    Id = 3,
                    StudentId = 1,
                    MealId = 3,
                    Rating = 5,
                    Comment = "Najbolji gulaš u menzi!",
                    Date = today.AddDays(-3)
                },
                new Review
                {
                    Id = 4,
                    StudentId = 3,
                    MealId = 1,
                    Rating = 4,
                    Comment = "Solidno jelo, brza usluga.",
                    Date = today.AddDays(-1)
                },
                new Review
                {
                    Id = 5,
                    StudentId = 2,
                    MealId = 6,
                    Rating = 5,
                    Comment = "Čokoladni kolač je savršen! 🍰",
                    Date = today.AddDays(-1)
                }
            );
        }
    }
}
