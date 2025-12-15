using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

#pragma warning disable CA1814 // Prefer jagged arrays over multidimensional

namespace SmartMenza.Data.Migrations
{
    /// <inheritdoc />
    public partial class UpdateMealsAndMenus : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropForeignKey(
                name: "FK_DailyMenus_Menus_MenuId",
                table: "DailyMenus");

            migrationBuilder.DropForeignKey(
                name: "FK_MenuMeals_Meals_MealId",
                table: "MenuMeals");

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 15, 0, 0, 0, 0, DateTimeKind.Local), 1 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 2,
                column: "Date",
                value: new DateTime(2025, 12, 15, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 16, 0, 0, 0, 0, DateTimeKind.Local), 3 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 16, 0, 0, 0, 0, DateTimeKind.Local), 2 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 5,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 17, 0, 0, 0, 0, DateTimeKind.Local), 5 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 6,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 17, 0, 0, 0, 0, DateTimeKind.Local), 4 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 7,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 18, 0, 0, 0, 0, DateTimeKind.Local), 6 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 8,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 18, 0, 0, 0, 0, DateTimeKind.Local), 5 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 9,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 19, 0, 0, 0, 0, DateTimeKind.Local), 7 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 10,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 19, 0, 0, 0, 0, DateTimeKind.Local), 1 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 11,
                column: "Date",
                value: new DateTime(2025, 12, 20, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 12,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 20, 0, 0, 0, 0, DateTimeKind.Local), 9 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 13,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 21, 0, 0, 0, 0, DateTimeKind.Local), 10 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 14,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 21, 0, 0, 0, 0, DateTimeKind.Local), 5 });

            migrationBuilder.UpdateData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 1,
                column: "Name",
                value: "Pileći file");

            migrationBuilder.UpdateData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 4,
                column: "Category",
                value: "Salata");

            migrationBuilder.UpdateData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 5,
                column: "Name",
                value: "Krumpir");

            migrationBuilder.InsertData(
                table: "Meals",
                columns: new[] { "Id", "Category", "Description", "ImageUrl", "Name" },
                values: new object[,]
                {
                    { 8, "Juha", "Juha s raznim povrćem", "", "Juha od povrća" },
                    { 9, "Juha", "Klasična juha od kokošjih kostiju", "", "Juha od kostiju" },
                    { 10, "Glavno jelo", "Špikana junetina u umaku", "", "Špikana junetina" },
                    { 11, "Prilog", "Obični njoki", "", "Njoki" },
                    { 12, "Salata", "Zelene salata", "", "Zelena salata" },
                    { 13, "Juha", "Krem juha od rajčice", "", "Rajčica juha" },
                    { 14, "Glavno jelo", "Teleći odrezak u umaku", "", "Teleći odrezak" },
                    { 15, "Prilog", "Kuhana bijela riža", "", "Riža" },
                    { 16, "Salata", "Svježa salata od kupusa", "", "Kupus salata" },
                    { 17, "Desert", "Palačinke s čokoladom", "", "Palačinke" },
                    { 18, "Glavno jelo", "Pohani oslić", "", "Riblji file" },
                    { 19, "Prilog", "Hrskavi pomfrit", "", "Pomfrit" }
                });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 2,
                column: "MealId",
                value: 1);

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 5, 1 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 4, 1 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 5,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 6, 1 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 6,
                column: "MealId",
                value: 8);

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 7,
                column: "MenuId",
                value: 2);

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 8,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 11, 2 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 9,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 12, 2 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 10,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 6, 2 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 11,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 9, 3 });

            migrationBuilder.InsertData(
                table: "MenuMeals",
                columns: new[] { "Id", "MealId", "MenuId" },
                values: new object[,]
                {
                    { 12, 3, 3 },
                    { 13, 5, 3 },
                    { 16, 6, 4 }
                });

            migrationBuilder.InsertData(
                table: "Menus",
                columns: new[] { "Id", "CreatorId" },
                values: new object[,]
                {
                    { 5, 1 },
                    { 6, 2 },
                    { 7, 1 },
                    { 8, 2 },
                    { 9, 2 },
                    { 10, 1 }
                });

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 1,
                column: "Date",
                value: new DateTime(2025, 12, 13, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 2,
                column: "Date",
                value: new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 3,
                column: "Date",
                value: new DateTime(2025, 12, 12, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 4,
                column: "Date",
                value: new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 1,
                column: "PasswordHash",
                value: "$2a$11$jTehF8mbvrwJBVwSiRIKRu1g3MoWCGX.2TX15LsWvGu/zE0R/OPFK");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 2,
                column: "PasswordHash",
                value: "$2a$11$beCjt0MbRtpmsi2XuMEKfOKInEv6PDjgjyIigqxV14WUIg8eGawSO");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 3,
                column: "PasswordHash",
                value: "$2a$11$Dyu7Piifz6rDIy4gnYlKPuX5uVL3uJ2tQMtsgeISXssyXjjZ3okdq");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 4,
                column: "PasswordHash",
                value: "$2a$11$57enxSEAuaXxA4yhibz28u0G47Fv36NeFGLgrkrwm3N3V8ktF3ZXW");

            migrationBuilder.InsertData(
                table: "DailyMenus",
                columns: new[] { "Id", "Date", "MealType", "MenuId" },
                values: new object[] { 15, new DateTime(2025, 12, 21, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 8 });

            migrationBuilder.InsertData(
                table: "MenuMeals",
                columns: new[] { "Id", "MealId", "MenuId" },
                values: new object[,]
                {
                    { 14, 10, 4 },
                    { 15, 11, 4 },
                    { 17, 13, 5 },
                    { 18, 14, 5 },
                    { 19, 15, 5 },
                    { 20, 16, 5 },
                    { 21, 17, 5 },
                    { 22, 8, 6 },
                    { 23, 18, 6 },
                    { 24, 19, 6 },
                    { 25, 13, 7 },
                    { 26, 2, 7 },
                    { 27, 15, 7 },
                    { 28, 12, 7 },
                    { 29, 7, 8 },
                    { 30, 3, 8 },
                    { 31, 11, 8 },
                    { 32, 4, 8 },
                    { 33, 17, 8 },
                    { 34, 1, 9 },
                    { 35, 5, 9 },
                    { 36, 12, 9 },
                    { 37, 2, 10 },
                    { 38, 15, 10 },
                    { 39, 17, 10 }
                });

            migrationBuilder.InsertData(
                table: "NutritionalValues",
                columns: new[] { "Id", "Calories", "Fat", "MealId", "Protein" },
                values: new object[,]
                {
                    { 8, 90.0, 2.0, 8, 4.0 },
                    { 9, 140.0, 4.0, 9, 9.0 },
                    { 10, 560.0, 22.0, 10, 40.0 },
                    { 11, 260.0, 6.0, 11, 7.0 },
                    { 12, 60.0, 1.0, 12, 2.0 },
                    { 13, 110.0, 3.0, 13, 4.0 },
                    { 14, 490.0, 15.0, 14, 38.0 },
                    { 15, 210.0, 2.0, 15, 5.0 },
                    { 16, 70.0, 1.0, 16, 2.0 },
                    { 17, 340.0, 14.0, 17, 7.0 },
                    { 18, 460.0, 20.0, 18, 34.0 },
                    { 19, 320.0, 15.0, 19, 5.0 }
                });

            migrationBuilder.AddForeignKey(
                name: "FK_DailyMenus_Menus_MenuId",
                table: "DailyMenus",
                column: "MenuId",
                principalTable: "Menus",
                principalColumn: "Id",
                onDelete: ReferentialAction.Restrict);

            migrationBuilder.AddForeignKey(
                name: "FK_MenuMeals_Meals_MealId",
                table: "MenuMeals",
                column: "MealId",
                principalTable: "Meals",
                principalColumn: "Id",
                onDelete: ReferentialAction.Restrict);
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropForeignKey(
                name: "FK_DailyMenus_Menus_MenuId",
                table: "DailyMenus");

            migrationBuilder.DropForeignKey(
                name: "FK_MenuMeals_Meals_MealId",
                table: "MenuMeals");

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 15);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 12);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 13);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 14);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 15);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 16);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 17);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 18);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 19);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 20);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 21);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 22);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 23);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 24);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 25);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 26);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 27);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 28);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 29);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 30);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 31);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 32);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 33);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 34);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 35);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 36);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 37);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 38);

            migrationBuilder.DeleteData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 39);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 8);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 9);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 10);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 11);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 12);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 13);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 14);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 15);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 16);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 17);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 18);

            migrationBuilder.DeleteData(
                table: "NutritionalValues",
                keyColumn: "Id",
                keyValue: 19);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 8);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 9);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 10);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 11);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 12);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 13);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 14);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 15);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 16);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 17);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 18);

            migrationBuilder.DeleteData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 19);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 5);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 6);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 7);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 8);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 9);

            migrationBuilder.DeleteData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 10);

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local), 2 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 2,
                column: "Date",
                value: new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 9, 0, 0, 0, 0, DateTimeKind.Local), 1 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 9, 0, 0, 0, 0, DateTimeKind.Local), 4 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 5,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 10, 0, 0, 0, 0, DateTimeKind.Local), 2 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 6,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 10, 0, 0, 0, 0, DateTimeKind.Local), 3 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 7,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 11, 0, 0, 0, 0, DateTimeKind.Local), 1 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 8,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 11, 0, 0, 0, 0, DateTimeKind.Local), 4 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 9,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 12, 0, 0, 0, 0, DateTimeKind.Local), 1 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 10,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 12, 0, 0, 0, 0, DateTimeKind.Local), 4 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 11,
                column: "Date",
                value: new DateTime(2025, 12, 13, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 12,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 13, 0, 0, 0, 0, DateTimeKind.Local), 3 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 13,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local), 1 });

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 14,
                columns: new[] { "Date", "MenuId" },
                values: new object[] { new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local), 4 });

            migrationBuilder.UpdateData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 1,
                column: "Name",
                value: "Pileći odrezak");

            migrationBuilder.UpdateData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 4,
                column: "Category",
                value: "Prilog");

            migrationBuilder.UpdateData(
                table: "Meals",
                keyColumn: "Id",
                keyValue: 5,
                column: "Name",
                value: "Krumpir prilog");

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 2,
                column: "MealId",
                value: 4);

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 1, 2 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 5, 2 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 5,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 4, 2 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 6,
                column: "MealId",
                value: 6);

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 7,
                column: "MenuId",
                value: 3);

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 8,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 4, 3 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 9,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 3, 4 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 10,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 5, 4 });

            migrationBuilder.UpdateData(
                table: "MenuMeals",
                keyColumn: "Id",
                keyValue: 11,
                columns: new[] { "MealId", "MenuId" },
                values: new object[] { 6, 4 });

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 1,
                column: "Date",
                value: new DateTime(2025, 12, 6, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 2,
                column: "Date",
                value: new DateTime(2025, 12, 7, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 3,
                column: "Date",
                value: new DateTime(2025, 12, 5, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 4,
                column: "Date",
                value: new DateTime(2025, 12, 7, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 1,
                column: "PasswordHash",
                value: "$2a$11$dMo0NyYgAFt5kTphk7YyDOFYgbdW.nd3SEJPhIBDW/ZGhqgDMHqeW");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 2,
                column: "PasswordHash",
                value: "$2a$11$rIueRK8KJNTm9X/5SsUXGeXaJVkKaQ7aXo2hSWrUv2oZ8r2agJySS");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 3,
                column: "PasswordHash",
                value: "$2a$11$L7Gn1cE2NYtsW30IWeoBk.wRfCOFmzr7kJ1YRHfsijttnQG2eqI5W");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 4,
                column: "PasswordHash",
                value: "$2a$11$Baz1/fRwwfpzOxb/4lc9W.Yy3Cu28L6NNVNR2I8qw.nn63U2Wnhfi");

            migrationBuilder.AddForeignKey(
                name: "FK_DailyMenus_Menus_MenuId",
                table: "DailyMenus",
                column: "MenuId",
                principalTable: "Menus",
                principalColumn: "Id",
                onDelete: ReferentialAction.Cascade);

            migrationBuilder.AddForeignKey(
                name: "FK_MenuMeals_Meals_MealId",
                table: "MenuMeals",
                column: "MealId",
                principalTable: "Meals",
                principalColumn: "Id",
                onDelete: ReferentialAction.Cascade);
        }
    }
}
