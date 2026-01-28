using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

namespace SmartMenza.Data.Migrations
{
    /// <inheritdoc />
    public partial class AddUserDataSexActivityAndMoreGoals : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.AddColumn<int>(
                name: "ActivityLevel",
                table: "UserData",
                type: "int",
                nullable: false,
                defaultValue: 0);

            migrationBuilder.AddColumn<string>(
                name: "Sex",
                table: "UserData",
                type: "nvarchar(1)",
                maxLength: 1,
                nullable: false,
                defaultValue: "");

            migrationBuilder.UpdateData(
                table: "ReviewReports",
                keyColumn: "Id",
                keyValue: 1,
                column: "CreatedAt",
                value: new DateTime(2026, 1, 27, 22, 0, 39, 419, DateTimeKind.Utc).AddTicks(1640));

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 23, 0, 39, 101, DateTimeKind.Local).AddTicks(5288), "$2a$11$F0K.MbWqziFjJxN9.zWp/eZOz1Leb2fcPy6THI.NKqirI/D/y23Vq" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 2,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 23, 0, 39, 209, DateTimeKind.Local).AddTicks(1374), "$2a$11$t8J7UnACyShYW7tEgOoB8.nXxXFGQ9prgSVsTKC4iPybTbNajo36q" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 23, 0, 39, 314, DateTimeKind.Local).AddTicks(5939), "$2a$11$GGmwMfB75Z.olq2v/K32eORzs8Ti9tF/8cKfiBNRYqVIU4NwCmuBO" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 4,
                column: "CreatedAt",
                value: new DateTime(2026, 1, 27, 23, 0, 39, 314, DateTimeKind.Local).AddTicks(6020));

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 5,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 23, 0, 39, 419, DateTimeKind.Local).AddTicks(201), "$2a$11$mvrWOpcebg2yrTZo09qr0u9KGui0XNoVgZVrkf3Jek5QPTIWgmZBG" });
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropColumn(
                name: "ActivityLevel",
                table: "UserData");

            migrationBuilder.DropColumn(
                name: "Sex",
                table: "UserData");

            migrationBuilder.UpdateData(
                table: "ReviewReports",
                keyColumn: "Id",
                keyValue: 1,
                column: "CreatedAt",
                value: new DateTime(2026, 1, 27, 15, 49, 0, 428, DateTimeKind.Utc).AddTicks(2713));

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 49, 0, 109, DateTimeKind.Local).AddTicks(6099), "$2a$11$L/GMIjvH74HpT5FHXtVHReM6s.Rjbo.BI0q1ju2/XMbN0ZWLr5t4u" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 2,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 49, 0, 216, DateTimeKind.Local).AddTicks(4913), "$2a$11$1IA8Mz1Nm3IFV7fI7jg5.uBtU8bsz1xVDGKdide/zvb4jDlXZSDsa" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 49, 0, 322, DateTimeKind.Local).AddTicks(2948), "$2a$11$r12DgF3bfW.QxjF6YnsNo.smw/kxAe4HQH7kV8s0fSjk7mkAwi6JW" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 4,
                column: "CreatedAt",
                value: new DateTime(2026, 1, 27, 16, 49, 0, 322, DateTimeKind.Local).AddTicks(3028));

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 5,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 49, 0, 428, DateTimeKind.Local).AddTicks(1223), "$2a$11$JeliRVMDc7WojliCoM/jR.vk9qoDcKFQrqp/YyCSuuLxZOe329LaO" });
        }
    }
}
