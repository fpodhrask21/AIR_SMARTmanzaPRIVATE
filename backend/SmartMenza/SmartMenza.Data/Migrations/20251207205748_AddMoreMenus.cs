using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

#pragma warning disable CA1814 // Prefer jagged arrays over multidimensional

namespace SmartMenza.Data.Migrations
{
    /// <inheritdoc />
    public partial class AddMoreMenus : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropColumn(
                name: "Date",
                table: "Menus");

            migrationBuilder.DropColumn(
                name: "MealType",
                table: "Menus");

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

            migrationBuilder.InsertData(
                table: "DailyMenus",
                columns: new[] { "Id", "Date", "MealType", "MenuId" },
                values: new object[,]
                {
                    { 1, new DateTime(2025, 12, 7, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 2, new DateTime(2025, 12, 7, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 3, new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 4, new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 }
                });

            migrationBuilder.UpdateData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 1,
                column: "CreatorId",
                value: 2);

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 1,
                column: "Date",
                value: new DateTime(2025, 12, 5, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 2,
                column: "Date",
                value: new DateTime(2025, 12, 6, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 3,
                column: "Date",
                value: new DateTime(2025, 12, 4, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "Comment", "Date" },
                values: new object[] { "Čokoladni kolač je savršen!", new DateTime(2025, 12, 6, 0, 0, 0, 0, DateTimeKind.Local) });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "Email", "PasswordHash" },
                values: new object[] { "marko@menza.hr", "$2a$11$SeynBfZMBA/FZ/Rn02kPhuVaeMH0mMpL3vJAr0FyMfsONeoVGdy5K" });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 2,
                columns: new[] { "Email", "FirstName", "LastName", "PasswordHash" },
                values: new object[] { "ivo@menza.hr", "Ivo", "Ivic", "$2a$11$ZWLBJaKDLXsM8VJqWwJN8uA1KsU4Wfr6hKJyFCmjgz9pu3MR4md4q" });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "Email", "PasswordHash" },
                values: new object[] { "ivan@student.hr", "$2a$11$Sd01w3e11c005lzcDCSFtuyCAtKTtKwermScgqV6wFPiuS5xqDaNi" });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "Email", "PasswordHash" },
                values: new object[] { "petra@student.hr", "$2a$11$eBDaEMX66YqpkZaBDe.JzuxFZPlvyQWTDOnp2LafZ6lrFA0BR3OBe" });

            migrationBuilder.CreateIndex(
                name: "IX_DailyMenus_MenuId",
                table: "DailyMenus",
                column: "MenuId");
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropTable(
                name: "DailyMenus");

            migrationBuilder.AddColumn<DateTime>(
                name: "Date",
                table: "Menus",
                type: "datetime2",
                nullable: false,
                defaultValue: new DateTime(1, 1, 1, 0, 0, 0, 0, DateTimeKind.Unspecified));

            migrationBuilder.AddColumn<string>(
                name: "MealType",
                table: "Menus",
                type: "nvarchar(20)",
                maxLength: 20,
                nullable: false,
                defaultValue: "");

            migrationBuilder.UpdateData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "CreatorId", "Date", "MealType" },
                values: new object[] { 1, new DateTime(2025, 11, 17, 0, 0, 0, 0, DateTimeKind.Local), "Doručak" });

            migrationBuilder.UpdateData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 2,
                columns: new[] { "Date", "MealType" },
                values: new object[] { new DateTime(2025, 11, 17, 0, 0, 0, 0, DateTimeKind.Local), "Ručak" });

            migrationBuilder.UpdateData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "Date", "MealType" },
                values: new object[] { new DateTime(2025, 11, 17, 0, 0, 0, 0, DateTimeKind.Local), "Večera" });

            migrationBuilder.UpdateData(
                table: "Menus",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "Date", "MealType" },
                values: new object[] { new DateTime(2025, 11, 18, 0, 0, 0, 0, DateTimeKind.Local), "Ručak" });

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 1,
                column: "Date",
                value: new DateTime(2025, 11, 15, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 2,
                column: "Date",
                value: new DateTime(2025, 11, 16, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 3,
                column: "Date",
                value: new DateTime(2025, 11, 14, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Reviews",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "Comment", "Date" },
                values: new object[] { "Čokoladni kolač je savršen! 🍰", new DateTime(2025, 11, 16, 0, 0, 0, 0, DateTimeKind.Local) });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "Email", "PasswordHash" },
                values: new object[] { "marko.horvat@menza.hr", "$2a$11$ENRFhlT4SUYChvsPPJHy4.O1uJgMatwYRz9J2HUimApbmZvLyaZXS" });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 2,
                columns: new[] { "Email", "FirstName", "LastName", "PasswordHash" },
                values: new object[] { "ana.kovac@menza.hr", "Ana", "Kovač", "$2a$11$kflBLPiVvUGOe2O6MUjNEe7SCPvVo/f8MQTIe9rcAX4WPRpqp4rxm" });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "Email", "PasswordHash" },
                values: new object[] { "ivan.novak@student.hr", "$2a$11$67WBdZ2F1oBeS.PLHOjaZOutjQJfFQm/1rLQDqet3QdqLx20dKYvC" });

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 4,
                columns: new[] { "Email", "PasswordHash" },
                values: new object[] { "petra.tomic@student.hr", "$2a$11$gKQd/ZKwHqQ88uFoPlqQ3OSCmpC.O077ZjulddnushYrYI1XB/9m6" });
        }
    }
}
