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
                    PasswordHash = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    LoginType = table.Column<string>(type: "nvarchar(20)", maxLength: 20, nullable: false),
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
                        onDelete: ReferentialAction.Cascade);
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
                        onDelete: ReferentialAction.Cascade);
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
                    { 1, "Glavno jelo", "Sočan pileći odrezak s povrćem", "", "Pileći odrezak" },
                    { 2, "Glavno jelo", "Kremasti rižoto s povrćem i parmezanom", "", "Vegetarijanski rižoto" },
                    { 3, "Glavno jelo", "Tradicionalni gulaš s domaćim rezancima", "", "Goveđi gulaš" },
                    { 4, "Prilog", "Svježa salata s rajčicom, krastavcima i paprikom", "", "Miješana salata" },
                    { 5, "Prilog", "Kuhani krumpir s maslacem i vlascem", "", "Krumpir prilog" },
                    { 6, "Desert", "Bogati čokoladni kolač s glazurom", "", "Čokoladni kolač" },
                    { 7, "Juha", "Domaća pileća juha s rezancima", "", "Pileća juha" }
                });

            migrationBuilder.InsertData(
                table: "Roles",
                columns: new[] { "Id", "Name" },
                values: new object[,]
                {
                    { 1, "Student" },
                    { 2, "Employee" }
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
                table: "Users",
                columns: new[] { "Id", "Email", "FirstName", "LastName", "LoginType", "PasswordHash", "RoleId" },
                values: new object[,]
                {
                    { 1, "marko@menza.hr", "Marko", "Horvat", "Email", "$2a$11$K6lF.QkWiJtmZ8aNp/hUUOdaiV/AQfq3WJxMC56wbnAgdraj4DXW.", 2 },
                    { 2, "ivo@menza.hr", "Ivo", "Ivic", "Email", "$2a$11$JdAegKxd8mzSXpx2vSnQtu74KrwugBdRAi1cqErOYENbExFTkhG.u", 2 },
                    { 3, "ivan@student.hr", "Ivan", "Novak", "Email", "$2a$11$/H6ZZsWKwa/6PMn8o8QbZe6U8EXUEuVWvn5V/XK6Hf7MzMcWrtDCC", 1 },
                    { 4, "petra@student.hr", "Petra", "Tomić", "Google", "$2a$11$kIVKqQiyl4B60I.nS9AWC.bCi6Gp/TbR0sEVPrCJqEIzuMGbLQcGG", 1 }
                });

            migrationBuilder.InsertData(
                table: "Menus",
                columns: new[] { "Id", "CreatorId" },
                values: new object[,]
                {
                    { 1, 2 },
                    { 2, 1 },
                    { 3, 2 },
                    { 4, 2 }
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
                    { 1, "Odličan pileći odrezak, very juicy!", new DateTime(2025, 12, 9, 0, 0, 0, 0, DateTimeKind.Local), false, 1, 5, 1 },
                    { 2, "Dobar rižoto, moglo bi biti više sira.", new DateTime(2025, 12, 10, 0, 0, 0, 0, DateTimeKind.Local), false, 2, 4, 2 },
                    { 3, "Najbolji gulaš u menzi!", new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local), false, 3, 5, 1 },
                    { 4, "Čokoladni kolač je savršen!", new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local), false, 6, 2, 2 },
                    { 5, "Odličan pileći odrezak, very juicy!", new DateTime(2025, 12, 7, 0, 0, 0, 0, DateTimeKind.Local), false, 1, 3, 2 },
                    { 6, "Dobar rižoto, moglo bi biti više sira.", new DateTime(2025, 12, 6, 0, 0, 0, 0, DateTimeKind.Local), false, 2, 1, 1 },
                    { 7, "Najbolji gulaš u menzi!", new DateTime(2025, 12, 5, 0, 0, 0, 0, DateTimeKind.Local), false, 3, 5, 2 },
                    { 8, "Čokoladni kolač je savršen!", new DateTime(2025, 12, 4, 0, 0, 0, 0, DateTimeKind.Local), false, 6, 3, 1 }
                });

            migrationBuilder.InsertData(
                table: "DailyMenus",
                columns: new[] { "Id", "Date", "MealType", "MenuId" },
                values: new object[,]
                {
                    { 1, new DateTime(2025, 12, 11, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 2, new DateTime(2025, 12, 11, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 3, new DateTime(2025, 12, 12, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 4, new DateTime(2025, 12, 12, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 },
                    { 5, new DateTime(2025, 12, 13, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 6, new DateTime(2025, 12, 13, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 7, new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 8, new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 },
                    { 9, new DateTime(2025, 12, 15, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 10, new DateTime(2025, 12, 15, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 },
                    { 11, new DateTime(2025, 12, 16, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 12, new DateTime(2025, 12, 16, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 13, new DateTime(2025, 12, 17, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 14, new DateTime(2025, 12, 17, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 }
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

            migrationBuilder.InsertData(
                table: "ReviewReports",
                columns: new[] { "Id", "CreatedAt", "IsResolved", "Reason", "ReporterUserId", "ReviewId" },
                values: new object[] { 1, new DateTime(2025, 12, 11, 17, 57, 29, 305, DateTimeKind.Utc).AddTicks(2444), false, "Uvredljiv komentar", 3, 4 });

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
