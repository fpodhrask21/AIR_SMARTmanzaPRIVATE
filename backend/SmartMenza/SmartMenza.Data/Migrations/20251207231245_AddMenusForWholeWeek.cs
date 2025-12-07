using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

#pragma warning disable CA1814 // Prefer jagged arrays over multidimensional

namespace SmartMenza.Data.Migrations
{
    /// <inheritdoc />
    public partial class AddMenusForWholeWeek : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 1,
                column: "Date",
                value: new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local));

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
                column: "Date",
                value: new DateTime(2025, 12, 9, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 4,
                column: "Date",
                value: new DateTime(2025, 12, 9, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.InsertData(
                table: "DailyMenus",
                columns: new[] { "Id", "Date", "MealType", "MenuId" },
                values: new object[,]
                {
                    { 5, new DateTime(2025, 12, 10, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 6, new DateTime(2025, 12, 10, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 7, new DateTime(2025, 12, 11, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 8, new DateTime(2025, 12, 11, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 },
                    { 9, new DateTime(2025, 12, 12, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 10, new DateTime(2025, 12, 12, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 },
                    { 11, new DateTime(2025, 12, 13, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 2 },
                    { 12, new DateTime(2025, 12, 13, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 3 },
                    { 13, new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local), "Večera", 1 },
                    { 14, new DateTime(2025, 12, 14, 0, 0, 0, 0, DateTimeKind.Local), "Ručak", 4 }
                });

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
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 5);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 6);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 7);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 8);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 9);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 10);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 11);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 12);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 13);

            migrationBuilder.DeleteData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 14);

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 1,
                column: "Date",
                value: new DateTime(2025, 12, 7, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 2,
                column: "Date",
                value: new DateTime(2025, 12, 7, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 3,
                column: "Date",
                value: new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "DailyMenus",
                keyColumn: "Id",
                keyValue: 4,
                column: "Date",
                value: new DateTime(2025, 12, 8, 0, 0, 0, 0, DateTimeKind.Local));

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
                column: "Date",
                value: new DateTime(2025, 12, 6, 0, 0, 0, 0, DateTimeKind.Local));

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 1,
                column: "PasswordHash",
                value: "$2a$11$SeynBfZMBA/FZ/Rn02kPhuVaeMH0mMpL3vJAr0FyMfsONeoVGdy5K");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 2,
                column: "PasswordHash",
                value: "$2a$11$ZWLBJaKDLXsM8VJqWwJN8uA1KsU4Wfr6hKJyFCmjgz9pu3MR4md4q");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 3,
                column: "PasswordHash",
                value: "$2a$11$Sd01w3e11c005lzcDCSFtuyCAtKTtKwermScgqV6wFPiuS5xqDaNi");

            migrationBuilder.UpdateData(
                table: "Users",
                keyColumn: "Id",
                keyValue: 4,
                column: "PasswordHash",
                value: "$2a$11$eBDaEMX66YqpkZaBDe.JzuxFZPlvyQWTDOnp2LafZ6lrFA0BR3OBe");
        }
    }
}
