using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

#pragma warning disable CA1814 // Prefer jagged arrays over multidimensional

namespace SmartMenza.Data.Migrations
{
    /// <inheritdoc />
    public partial class SeedInitialData : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.InsertData(
                table: "Employees",
                columns: new[] { "Id", "Email", "FirstName", "LastName", "PasswordHash" },
                values: new object[,]
                {
                    { 1, "test1@menza.hr", "Marko", "Horvat", "test1" },
                    { 2, "test2@menza.hr", "Ana", "Kovač", "test2" }
                });

            migrationBuilder.InsertData(
                table: "Meals",
                columns: new[] { "Id", "Category", "Description", "ImageUrl", "Name" },
                values: new object[,]
                {
                    { 1, "Glavno jelo", "Sočan pileći odrezak s povrćem", "https://example.com/images/pileci-odrezak.jpg", "Pileći odrezak" },
                    { 2, "Glavno jelo", "Kremasti rižoto s povrćem i parmezanom", "https://example.com/images/rizoto.jpg", "Vegetarijanski rižoto" },
                    { 3, "Glavno jelo", "Tradicionalni gulaš s domaćim rezancima", "https://example.com/images/gulas.jpg", "Goveđi gulaš" },
                    { 4, "Prilog", "Svježa salata s rajčicom, krastavcima i paprikom", "https://example.com/images/salata.jpg", "Miješana salata" },
                    { 5, "Prilog", "Kuhani krumpir s maslacem i vlascem", "https://example.com/images/krumpir.jpg", "Krumpir prilog" },
                    { 6, "Desert", "Bogati čokoladni kolač s glazurom", "https://example.com/images/kolac.jpg", "Čokoladni kolač" },
                    { 7, "Juha", "Domaća pileća juha s rezancima", "https://example.com/images/juha.jpg", "Pileća juha" }
                });

            migrationBuilder.InsertData(
                table: "Students",
                columns: new[] { "Id", "Email", "FirstName", "LastName", "LoginType", "PasswordHash" },
                values: new object[,]
                {
                    { 1, "ivo.ivic@student.hr", "Ivo", "Ivić", "Email", "test" },
                    { 2, "petra.tomic@student.hr", "Petra", "Tomić", "Email", "test" },
                    { 3, "luka.babic@student.hr", "Luka", "Babić", "Email", "test" }
                });

            migrationBuilder.InsertData(
                table: "Menus",
                columns: new[] { "Id", "Date", "EmployeeId", "MealType" },
                values: new object[,]
                {
                    { 1, new DateTime(2025, 11, 3, 0, 0, 0, 0, DateTimeKind.Local), 1, "Doručak" },
                    { 2, new DateTime(2025, 11, 3, 0, 0, 0, 0, DateTimeKind.Local), 1, "Ručak" },
                    { 3, new DateTime(2025, 11, 3, 0, 0, 0, 0, DateTimeKind.Local), 2, "Večera" },
                    { 4, new DateTime(2025, 11, 4, 0, 0, 0, 0, DateTimeKind.Local), 2, "Ručak" }
                });

            migrationBuilder.InsertData(
                table: "NutritionGoals",
                columns: new[] { "Id", "DailyCalories", "DailyFat", "DailyProtein", "StudentId" },
                values: new object[,]
                {
                    { 1, 2500, 70, 120, 1 },
                    { 2, 2000, 60, 80, 2 },
                    { 3, 2800, 80, 150, 3 }
                });

            migrationBuilder.InsertData(
                table: "NutritionalValues",
                columns: new[] { "Id", "Calories", "Fat", "MealId", "Protein" },
                values: new object[,]
                {
                    { 1, 450.0, 12.0, 1, 35.0 },
                    { 2, 380.0, 8.0, 2, 12.0 },
                    { 3, 520.0, 18.0, 3, 42.0 },
                    { 4, 80.0, 2.0, 4, 3.0 },
                    { 5, 180.0, 5.0, 5, 4.0 },
                    { 6, 320.0, 15.0, 6, 6.0 },
                    { 7, 120.0, 3.0, 7, 8.0 }
                });

            migrationBuilder.InsertData(
                table: "Reviews",
                columns: new[] { "Id", "Comment", "Date", "MealId", "Rating", "StudentId" },
                values: new object[,]
                {
                    { 1, "Odličan pileći odrezak, very juicy!", new DateTime(2025, 11, 1, 0, 0, 0, 0, DateTimeKind.Local), 1, 5, 1 },
                    { 2, "Dobar rižoto, moglo bi biti više sira.", new DateTime(2025, 11, 2, 0, 0, 0, 0, DateTimeKind.Local), 2, 4, 2 },
                    { 3, "Najbolji gulaš u menzi!", new DateTime(2025, 10, 31, 0, 0, 0, 0, DateTimeKind.Local), 3, 5, 1 },
                    { 4, "Solidno jelo, brza usluga.", new DateTime(2025, 11, 2, 0, 0, 0, 0, DateTimeKind.Local), 1, 4, 3 },
                    { 5, "Čokoladni kolač je savršen! 🍰", new DateTime(2025, 11, 2, 0, 0, 0, 0, DateTimeKind.Local), 6, 5, 2 }
                });

            migrationBuilder.InsertData(
                table: "MenuMeals",
                columns: new[] { "Id", "MealId", "MenuId" },
                values: new object[,]
                {
                    { 1, 7, 1 },
                    { 2, 4, 1 },
                    { 3, 1, 2 },
                    { 4, 5, 2 },
                    { 5, 4, 2 },
                    { 6, 6, 2 },
                    { 7, 2, 3 },
                    { 8, 4, 3 },
                    { 9, 3, 4 },
                    { 10, 5, 4 },
                    { 11, 6, 4 }
                });
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 2);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 3);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 4);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 5);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 6);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 7);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 8);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 9);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 10);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 11);

            migrationBuilder.DeleteData(
                table: "NutritionGoals",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "NutritionGoals",
                keyColumn: "Id",
                keyValue: 2);

            migrationBuilder.DeleteData(
                table: "NutritionGoals",
                keyColumn: "Id",
                keyValue: 3);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 2);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 3);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 4);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 5);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 6);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 7);

            migrationBuilder.DeleteData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 2);

            migrationBuilder.DeleteData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 3);

            migrationBuilder.DeleteData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 4);

            migrationBuilder.DeleteData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 5);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 2);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 3);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 4);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 5);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 6);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 7);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 2);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 3);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 4);

            migrationBuilder.DeleteData(
                table: "Students",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "Students",
                keyColumn: "Id",
                keyValue: 2);

            migrationBuilder.DeleteData(
                table: "Students",
                keyColumn: "Id",
                keyValue: 3);

            migrationBuilder.DeleteData(
                table: "Employees",
                keyColumn: "Id",
                keyValue: 1);

            migrationBuilder.DeleteData(
                table: "Employees",
                keyColumn: "Id",
                keyValue: 2);
        }
    }
}
