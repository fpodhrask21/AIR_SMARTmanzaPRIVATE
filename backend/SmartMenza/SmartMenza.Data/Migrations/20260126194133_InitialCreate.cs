using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

#pragma warning disable CA1814 // Prefer jagged arrays over multidimensional

namespace SmartMenza.Data.Migrations
{
    /// <inheritdoc />
    public partial class InitialCreate : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.CreateTable(
                name: "Meals",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    Name = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    Description = table.Column<string>(type: "nvarchar(300)", maxLength: 300, nullable: false),
                    ImageUrl = table.Column<string>(type: "nvarchar(200)", maxLength: 200, nullable: false),
                    Category = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_Meals", x => x.Id);
                });

            migrationBuilder.CreateTable(
                name: "Roles",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    Name = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_Roles", x => x.Id);
                });

            migrationBuilder.CreateTable(
                name: "NutritionalValues",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    Calories = table.Column<double>(type: "float", nullable: false),
                    Protein = table.Column<double>(type: "float", nullable: false),
                    Fat = table.Column<double>(type: "float", nullable: false),
                    MealId = table.Column<int>(type: "int", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_NutritionalValues", x => x.Id);
                    table.ForeignKey(
                        name: "FK_NutritionalValues_Meals_MealId",
                        column: x => x.MealId,
                        principalTable: "Meals",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Cascade);
                });

            migrationBuilder.CreateTable(
                name: "Users",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    FirstName = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    LastName = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    Email = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    RoleId = table.Column<int>(type: "int", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_Users", x => x.Id);
                    table.ForeignKey(
                        name: "FK_Users_Roles_RoleId",
                        column: x => x.RoleId,
                        principalTable: "Roles",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "Menus",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    CreatorId = table.Column<int>(type: "int", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_Menus", x => x.Id);
                    table.ForeignKey(
                        name: "FK_Menus_Users_CreatorId",
                        column: x => x.CreatorId,
                        principalTable: "Users",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "NutritionGoals",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    DailyCalories = table.Column<int>(type: "int", nullable: false),
                    DailyProtein = table.Column<int>(type: "int", nullable: false),
                    DailyFat = table.Column<int>(type: "int", nullable: false),
                    UserId = table.Column<int>(type: "int", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_NutritionGoals", x => x.Id);
                    table.ForeignKey(
                        name: "FK_NutritionGoals_Users_UserId",
                        column: x => x.UserId,
                        principalTable: "Users",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Cascade);
                });

            migrationBuilder.CreateTable(
                name: "Reviews",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    Date = table.Column<DateTime>(type: "datetime2", nullable: false),
                    Comment = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: false),
                    Rating = table.Column<int>(type: "int", nullable: false),
                    IsHidden = table.Column<bool>(type: "bit", nullable: false),
                    UserId = table.Column<int>(type: "int", nullable: false),
                    MealId = table.Column<int>(type: "int", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_Reviews", x => x.Id);
                    table.ForeignKey(
                        name: "FK_Reviews_Meals_MealId",
                        column: x => x.MealId,
                        principalTable: "Meals",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Cascade);
                    table.ForeignKey(
                        name: "FK_Reviews_Users_UserId",
                        column: x => x.UserId,
                        principalTable: "Users",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Cascade);
                });

            migrationBuilder.CreateTable(
                name: "UserAuthProviders",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    UserId = table.Column<int>(type: "int", nullable: false),
                    ProviderName = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    ProviderUserId = table.Column<string>(type: "nvarchar(255)", maxLength: 255, nullable: true),
                    PasswordHash = table.Column<string>(type: "nvarchar(255)", maxLength: 255, nullable: true),
                    CreatedAt = table.Column<DateTime>(type: "datetime2", nullable: false),
                    LastUsedAt = table.Column<DateTime>(type: "datetime2", nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_UserAuthProviders", x => x.Id);
                    table.ForeignKey(
                        name: "FK_UserAuthProviders_Users_UserId",
                        column: x => x.UserId,
                        principalTable: "Users",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Cascade);
                });

            migrationBuilder.CreateTable(
                name: "DailyMenus",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    Date = table.Column<DateTime>(type: "datetime2", nullable: false),
                    MealType = table.Column<string>(type: "nvarchar(20)", maxLength: 20, nullable: false),
                    MenuId = table.Column<int>(type: "int", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_DailyMenus", x => x.Id);
                    table.ForeignKey(
                        name: "FK_DailyMenus_Menus_MenuId",
                        column: x => x.MenuId,
                        principalTable: "Menus",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "MenuMeals",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    MenuId = table.Column<int>(type: "int", nullable: false),
                    MealId = table.Column<int>(type: "int", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_MenuMeals", x => x.Id);
                    table.ForeignKey(
                        name: "FK_MenuMeals_Meals_MealId",
                        column: x => x.MealId,
                        principalTable: "Meals",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Restrict);
                    table.ForeignKey(
                        name: "FK_MenuMeals_Menus_MenuId",
                        column: x => x.MenuId,
                        principalTable: "Menus",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Cascade);
                });

            migrationBuilder.CreateTable(
                name: "ReviewReports",
                columns: table => new
                {
                    Id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    Reason = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: false),
                    CreatedAt = table.Column<DateTime>(type: "datetime2", nullable: false),
                    ReporterUserId = table.Column<int>(type: "int", nullable: false),
                    ReviewId = table.Column<int>(type: "int", nullable: false),
                    IsResolved = table.Column<bool>(type: "bit", nullable: false)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_ReviewReports", x => x.Id);
                    table.ForeignKey(
                        name: "FK_ReviewReports_Reviews_ReviewId",
                        column: x => x.ReviewId,
                        principalTable: "Reviews",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Cascade);
                    table.ForeignKey(
                        name: "FK_ReviewReports_Users_ReporterUserId",
                        column: x => x.ReporterUserId,
                        principalTable: "Users",
                        principalColumn: "Id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.InsertData(
                table: "Meals",
                columns: new[] { "Id", "Category", "Description", "ImageUrl", "Name" },
                values: new object[,]
                {
                    { 1, "Glavno jelo", "Sočan pileći odrezak s povrćem", "", "Pileći file" },
                    { 2, "Glavno jelo", "Kremasti rižoto s povrćem i parmezanom", "", "Vegetarijanski rižoto" },
                    { 3, "Glavno jelo", "Tradicionalni gulaš s domaćim rezancima", "", "Goveđi gulaš" },
                    { 4, "Salata", "Svježa salata s rajčicom, krastavcima i paprikom", "", "Miješana salata" },
                    { 5, "Prilog", "Kuhani krumpir s maslacem i vlascem", "", "Krumpir" },
                    { 6, "Desert", "Bogati čokoladni kolač s glazurom", "", "Čokoladni kolač" },
                    { 7, "Juha", "Domaća pileća juha s rezancima", "", "Pileća juha" },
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

            migrationBuilder.InsertData(
                table: "Roles",
                columns: new[] { "Id", "Name" },
                values: new object[,]
                {
                    { 1, "Student" },
                    { 2, "Employee" },
                    { 3, "Admin" }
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
                    { 7, 120.0, 3.0, 7, 8.0 },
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

            migrationBuilder.InsertData(
                table: "Users",
                columns: new[] { "Id", "Email", "FirstName", "LastName", "RoleId" },
                values: new object[,]
                {
                    { 1, "marko.horvat@menza.hr", "Marko", "Horvat", 2 },
                    { 2, "ivo@menza.hr", "Ivo", "Ivic", 2 },
                    { 3, "ivan@student.hr", "Ivan", "Novak", 1 },
                    { 4, "petra@student.hr", "Petra", "Tomić", 1 },
                    { 5, "admin@menza.hr", "Admin", "1", 3 }
                });

            migrationBuilder.InsertData(
                table: "Menus",
                columns: new[] { "Id", "CreatorId" },
                values: new object[,]
                {
                    { 1, 2 },
                    { 2, 1 },
                    { 3, 2 },
                    { 4, 2 },
                    { 5, 1 },
                    { 6, 2 },
                    { 7, 1 },
                    { 8, 2 },
                    { 9, 2 },
                    { 10, 1 }
                });

            migrationBuilder.InsertData(
                table: "NutritionGoals",
                columns: new[] { "Id", "DailyCalories", "DailyFat", "DailyProtein", "UserId" },
                values: new object[,]
                {
                    { 1, 2500, 70, 120, 1 },
                    { 2, 2000, 60, 80, 2 }
                });

            migrationBuilder.InsertData(
                table: "Reviews",
                columns: new[] { "Id", "Comment", "Date", "IsHidden", "MealId", "Rating", "UserId" },
                values: new object[,]
                {
                    { 1, "Odličan pileći odrezak, very juicy!", new DateTime(2026, 1, 24, 0, 0, 0, 0, DateTimeKind.Local), false, 1, 5, 3 },
                    { 2, "Dobar rižoto, moglo bi biti više sira.", new DateTime(2026, 1, 25, 0, 0, 0, 0, DateTimeKind.Local), false, 2, 4, 3 },
                    { 3, "Najbolji gulaš u menzi!", new DateTime(2026, 1, 23, 0, 0, 0, 0, DateTimeKind.Local), false, 3, 5, 3 },
                    { 4, "Čokoladni kolač je savršen!", new DateTime(2026, 1, 23, 0, 0, 0, 0, DateTimeKind.Local), false, 6, 2, 3 },
                    { 5, "Odličan pileći odrezak, very juicy!", new DateTime(2026, 1, 22, 0, 0, 0, 0, DateTimeKind.Local), false, 1, 3, 4 },
                    { 6, "Dobar rižoto, moglo bi biti više sira.", new DateTime(2026, 1, 21, 0, 0, 0, 0, DateTimeKind.Local), false, 2, 1, 4 },
                    { 7, "Najbolji gulaš u menzi!", new DateTime(2026, 1, 20, 0, 0, 0, 0, DateTimeKind.Local), false, 3, 5, 4 },
                    { 8, "Čokoladni kolač je savršen!", new DateTime(2026, 1, 19, 0, 0, 0, 0, DateTimeKind.Local), false, 6, 3, 4 },
                    { 9, "test", new DateTime(2026, 1, 24, 0, 0, 0, 0, DateTimeKind.Local), false, 4, 5, 3 },
                    { 10, "test", new DateTime(2026, 1, 25, 0, 0, 0, 0, DateTimeKind.Local), false, 5, 4, 3 },
                    { 11, "test", new DateTime(2026, 1, 23, 0, 0, 0, 0, DateTimeKind.Local), false, 7, 5, 3 },
                    { 12, "test", new DateTime(2026, 1, 23, 0, 0, 0, 0, DateTimeKind.Local), false, 8, 2, 3 },
                    { 13, "test", new DateTime(2026, 1, 22, 0, 0, 0, 0, DateTimeKind.Local), false, 4, 3, 4 },
                    { 14, "test", new DateTime(2026, 1, 21, 0, 0, 0, 0, DateTimeKind.Local), false, 5, 1, 4 },
                    { 15, "test", new DateTime(2026, 1, 20, 0, 0, 0, 0, DateTimeKind.Local), false, 7, 5, 4 },
                    { 16, "test", new DateTime(2026, 1, 19, 0, 0, 0, 0, DateTimeKind.Local), false, 8, 3, 4 }
                });

            migrationBuilder.InsertData(
                table: "UserAuthProviders",
                columns: new[] { "Id", "CreatedAt", "LastUsedAt", "PasswordHash", "ProviderName", "ProviderUserId", "UserId" },
                values: new object[,]
                {
                    { 1, new DateTime(2026, 1, 26, 20, 41, 32, 799, DateTimeKind.Local).AddTicks(7814), null, "$2a$11$83z/YK7UrwY4bnchcGW7CeD5fTpSGnH..tFPLWdaXjL1Aytk99cMi", "Standard", null, 1 },
                    { 2, new DateTime(2026, 1, 26, 20, 41, 32, 904, DateTimeKind.Local).AddTicks(3255), null, "$2a$11$AhqzL2S2LkVvSUlIyjMaD.auZw3ls7QDgD/Z412ykgGtds52Aq.Za", "Standard", null, 2 },
                    { 3, new DateTime(2026, 1, 26, 20, 41, 33, 9, DateTimeKind.Local).AddTicks(200), null, "$2a$11$3kMl/sIPJCKW0pW57mJAbOxWcm3cy8dAUJrJyJp7WFdMQAj8IZkc6", "Standard", null, 3 },
                    { 4, new DateTime(2026, 1, 26, 20, 41, 33, 9, DateTimeKind.Local).AddTicks(274), null, null, "Google", "google_test_id_123", 4 },
                    { 5, new DateTime(2026, 1, 26, 20, 41, 33, 112, DateTimeKind.Local).AddTicks(685), null, "$2a$11$vacSzl6hT3r37yfQTCUwBeiJzvXsx64moYLWq/WjJWKU2PgneZdMm", "Standard", null, 5 }
                });

            migrationBuilder.InsertData(
                table: "DailyMenus",
                columns: new[] { "Id", "Date", "MealType", "MenuId" },
                values: new object[,]
                {
                    { 1, new DateTime(2026, 1, 26, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 1 },
                    { 2, new DateTime(2026, 1, 26, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 3, new DateTime(2026, 1, 27, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 4, new DateTime(2026, 1, 27, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 5, new DateTime(2026, 1, 28, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 5 },
                    { 6, new DateTime(2026, 1, 28, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 4 },
                    { 7, new DateTime(2026, 1, 29, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 6 },
                    { 8, new DateTime(2026, 1, 29, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 5 },
                    { 9, new DateTime(2026, 1, 30, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 7 },
                    { 10, new DateTime(2026, 1, 30, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 1 },
                    { 11, new DateTime(2026, 1, 31, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 12, new DateTime(2026, 1, 31, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 9 },
                    { 13, new DateTime(2026, 2, 1, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 10 },
                    { 14, new DateTime(2026, 2, 1, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 5 },
                    { 15, new DateTime(2026, 2, 1, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 8 }
                });

            migrationBuilder.InsertData(
                table: "MenuMeals",
                columns: new[] { "Id", "MealId", "MenuId" },
                values: new object[,]
                {
                    { 1, 7, 1 },
                    { 2, 1, 1 },
                    { 3, 5, 1 },
                    { 4, 4, 1 },
                    { 5, 6, 1 },
                    { 6, 8, 2 },
                    { 7, 2, 2 },
                    { 8, 11, 2 },
                    { 9, 12, 2 },
                    { 10, 6, 2 },
                    { 11, 9, 3 },
                    { 12, 3, 3 },
                    { 13, 5, 3 },
                    { 14, 10, 4 },
                    { 15, 11, 4 },
                    { 16, 6, 4 },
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
                table: "ReviewReports",
                columns: new[] { "Id", "CreatedAt", "IsResolved", "Reason", "ReporterUserId", "ReviewId" },
                values: new object[] { 1, new DateTime(2026, 1, 26, 19, 41, 33, 112, DateTimeKind.Utc).AddTicks(2117), false, "Uvredljiv komentar", 3, 4 });

            migrationBuilder.CreateIndex(
                name: "IX_DailyMenus_MenuId",
                table: "DailyMenus",
                column: "MenuId");

            migrationBuilder.CreateIndex(
                name: "IX_MenuMeals_MealId",
                table: "MenuMeals",
                column: "MealId");

            migrationBuilder.CreateIndex(
                name: "IX_MenuMeals_MenuId",
                table: "MenuMeals",
                column: "MenuId");

            migrationBuilder.CreateIndex(
                name: "IX_Menus_CreatorId",
                table: "Menus",
                column: "CreatorId");

            migrationBuilder.CreateIndex(
                name: "IX_NutritionalValues_MealId",
                table: "NutritionalValues",
                column: "MealId",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_NutritionGoals_UserId",
                table: "NutritionGoals",
                column: "UserId");

            migrationBuilder.CreateIndex(
                name: "IX_ReviewReports_ReporterUserId",
                table: "ReviewReports",
                column: "ReporterUserId");

            migrationBuilder.CreateIndex(
                name: "IX_ReviewReports_ReviewId",
                table: "ReviewReports",
                column: "ReviewId");

            migrationBuilder.CreateIndex(
                name: "IX_Reviews_MealId",
                table: "Reviews",
                column: "MealId");

            migrationBuilder.CreateIndex(
                name: "IX_Reviews_UserId",
                table: "Reviews",
                column: "UserId");

            migrationBuilder.CreateIndex(
                name: "IX_UserAuthProviders_UserId_ProviderName",
                table: "UserAuthProviders",
                columns: new[] { "UserId", "ProviderName" },
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_Users_Email",
                table: "Users",
                column: "Email",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_Users_RoleId",
                table: "Users",
                column: "RoleId");
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropTable(
                name: "DailyMenus");

            migrationBuilder.DropTable(
                name: "MenuMeals");

            migrationBuilder.DropTable(
                name: "NutritionalValues");

            migrationBuilder.DropTable(
                name: "NutritionGoals");

            migrationBuilder.DropTable(
                name: "ReviewReports");

            migrationBuilder.DropTable(
                name: "UserAuthProviders");

            migrationBuilder.DropTable(
                name: "Menus");

            migrationBuilder.DropTable(
                name: "Reviews");

            migrationBuilder.DropTable(
                name: "Meals");

            migrationBuilder.DropTable(
                name: "Users");

            migrationBuilder.DropTable(
                name: "Roles");
        }
    }
}
