using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

namespace SmartMenza.Data.Migrations
{
    /// <inheritdoc />
    public partial class AddUserData : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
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

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.UpdateData(
                table: "ReviewReports",
                keyColumn: "Id",
                keyValue: 1,
                column: "CreatedAt",
                value: new DateTime(2026, 1, 27, 15, 40, 58, 460, DateTimeKind.Utc).AddTicks(687));

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 1,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 40, 58, 143, DateTimeKind.Local).AddTicks(550), "$2a$11$QXgTC.IqLiqzis/MflCLz.pPg7A/FPtJ3u9wdxjCPgew/hlF/BdL6" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 2,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 40, 58, 249, DateTimeKind.Local).AddTicks(5524), "$2a$11$8pWC6l6.7xsbAyJbnXIZ4egoDzjR07oA3VKGnO98hLEhYrGPZH9/S" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 3,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 40, 58, 354, DateTimeKind.Local).AddTicks(7849), "$2a$11$fvSDHB4QR45ZMylQqGKViOuUW2a2lmFFHcP5.MsKi8ZOWT3SEfoEm" });

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 4,
                column: "CreatedAt",
                value: new DateTime(2026, 1, 27, 16, 40, 58, 354, DateTimeKind.Local).AddTicks(7928));

            migrationBuilder.UpdateData(
                table: "UserAuthProviders",
                keyColumn: "Id",
                keyValue: 5,
                columns: new[] { "CreatedAt", "PasswordHash" },
                values: new object[] { new DateTime(2026, 1, 27, 16, 40, 58, 459, DateTimeKind.Local).AddTicks(9231), "$2a$11$QpfTDCL5oNWmLxfE1ybCkujg5XXfvOTXHzgT.Q4dDZwuvVGlcgJqS" });
        }
    }
}
