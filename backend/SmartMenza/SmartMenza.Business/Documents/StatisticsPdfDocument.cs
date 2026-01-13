using QuestPDF.Fluent;
using QuestPDF.Helpers;
using QuestPDF.Infrastructure;
using SmartMenza.Business.Models.Statistics;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Documents
{
    public class StatisticsPdfDocument
    {
        private readonly StatisticsExportDto _data;

        public StatisticsPdfDocument(StatisticsExportDto data)
        {
            _data = data;
        }

        public byte[] GeneratePdf()
        {
            QuestPDF.Settings.License = LicenseType.Community;

            var document = Document.Create(container =>
            {
                container.Page(page =>
                {
                    page.Size(PageSizes.A4);
                    page.Margin(2, Unit.Centimetre);
                    page.PageColor(Colors.White);
                    page.DefaultTextStyle(x => x.FontSize(11));

                    page.Header().Element(ComposeHeader);
                    page.Content().Element(ComposeContent);
                    page.Footer().Element(ComposeFooter);
                });
            });

            return document.GeneratePdf();
        }

        private void ComposeHeader(IContainer container)
        {
            container.Column(column =>
            {
                column.Item().Row(row =>
                {
                    row.RelativeItem().Column(col =>
                    {
                        col.Item().Text("SmartMenza")
                            .FontSize(20)
                            .Bold()
                            .FontColor(Colors.Blue.Darken2);

                        col.Item().Text("Izvještaj statistike recenzija")
                            .FontSize(12)
                            .FontColor(Colors.Grey.Darken1);
                    });

                    row.RelativeItem().AlignRight().Column(col =>
                    {
                        col.Item().Text($"Period: {_data.From:dd.MM.yyyy} - {_data.To:dd.MM.yyyy}")
                            .FontSize(10);

                        col.Item().Text($"Generirano: {DateTime.Now:dd.MM.yyyy HH:mm}")
                            .FontSize(9)
                            .FontColor(Colors.Grey.Medium);
                    });
                });

                column.Item()
                    .PaddingTop(10)
                    .BorderBottom(1)
                    .BorderColor(Colors.Grey.Lighten2);
            });
        }

        private void ComposeContent(IContainer container)
        {
            container.PaddingVertical(20).Column(column =>
            {
                column.Spacing(20);

                column.Item().Element(ComposeOverviewCards);

                if (_data.MostReviewedMeals?.Any() == true)
                    column.Item().Element(ComposeMostReviewedMeals);

                if (_data.TopRatedMeals?.Any() == true)
                    column.Item().Element(ComposeTopRatedMeals);

                if (_data.LowestRatedMeals?.Any() == true)
                    column.Item().Element(ComposeLowestRatedMeals);
            });
        }

        private void ComposeOverviewCards(IContainer container)
        {
            container.Row(row =>
            {
                row.Spacing(10);

                row.RelativeItem().Background(Colors.Blue.Lighten4).Padding(15).Column(column =>
                {
                    column.Item().Text("Ukupno recenzija")
                        .FontSize(12)
                        .FontColor(Colors.Grey.Darken2);

                    column.Item().Text(_data.TotalReviews.ToString())
                        .FontSize(28)
                        .Bold();
                });

                row.RelativeItem().Background(Colors.Green.Lighten4).Padding(15).Column(column =>
                {
                    column.Item().Text("Različitih jela")
                        .FontSize(12)
                        .FontColor(Colors.Grey.Darken2);

                    column.Item().Text(_data.MostReviewedMeals?.Count.ToString() ?? "0")
                        .FontSize(28)
                        .Bold();
                });

                row.RelativeItem().Background(Colors.Orange.Lighten4).Padding(15).Column(column =>
                {
                    column.Item().Text("Najpopularnije")
                        .FontSize(12)
                        .FontColor(Colors.Grey.Darken2);

                    var topMeal = _data.MostReviewedMeals?.FirstOrDefault();
                    if (topMeal != null)
                    {
                        column.Item().Text(topMeal.MealName)
                            .FontSize(14)
                            .Bold();

                        column.Item().Text($"⭐ {topMeal.AverageRating:F1}")
                            .FontSize(12);
                    }
                });
            });
        }

        private void ComposeMostReviewedMeals(IContainer container)
        {
            container.Column(column =>
            {
                column.Item().PaddingBottom(10).Text("📊 Najpopularnija jela")
                    .FontSize(16)
                    .Bold()
                    .FontColor(Colors.Blue.Darken2);

                column.Item().Table(table =>
                {
                    table.ColumnsDefinition(columns =>
                    {
                        columns.ConstantColumn(40);
                        columns.RelativeColumn(3);
                        columns.RelativeColumn(1);
                        columns.RelativeColumn(1);
                    });

                    table.Header(header =>
                    {
                        header.Cell().Background(Colors.Grey.Lighten2).Padding(8).Text("#").Bold();
                        header.Cell().Background(Colors.Grey.Lighten2).Padding(8).Text("Naziv jela").Bold();
                        header.Cell().Background(Colors.Grey.Lighten2).Padding(8).Text("Recenzije").Bold();
                        header.Cell().Background(Colors.Grey.Lighten2).Padding(8).Text("Ocjena").Bold();
                    });

                    int rank = 1;
                    foreach (var meal in _data.MostReviewedMeals.Take(10))
                    {
                        var bgColor = rank % 2 == 0 ? Colors.Grey.Lighten4 : Colors.White;

                        table.Cell().Background(bgColor).Padding(8).Text(rank.ToString());
                        table.Cell().Background(bgColor).Padding(8).Text(meal.MealName);
                        table.Cell().Background(bgColor).Padding(8).Text(meal.ReviewsCount.ToString()).AlignCenter();
                        table.Cell().Background(bgColor).Padding(8).Text($"⭐ {meal.AverageRating:F1}").AlignCenter();

                        rank++;
                    }
                });
            });
        }

        private void ComposeTopRatedMeals(IContainer container)
        {
            container.Column(column =>
            {
                column.Item().PaddingBottom(10).Text("🏆 Najbolje ocijenjena jela")
                    .FontSize(16)
                    .Bold()
                    .FontColor(Colors.Green.Darken2);

                column.Item().Table(table =>
                {
                    table.ColumnsDefinition(columns =>
                    {
                        columns.RelativeColumn(3);
                        columns.RelativeColumn(1);
                        columns.RelativeColumn(1);
                    });

                    table.Header(header =>
                    {
                        header.Cell().Background(Colors.Green.Lighten3).Padding(8).Text("Naziv jela").Bold();
                        header.Cell().Background(Colors.Green.Lighten3).Padding(8).Text("Ocjena").Bold();
                        header.Cell().Background(Colors.Green.Lighten3).Padding(8).Text("Recenzije").Bold();
                    });

                    foreach (var meal in _data.TopRatedMeals.Take(5))
                    {
                        table.Cell().Padding(8).Text(meal.MealName);
                        table.Cell().Padding(8).Text($"⭐ {meal.AverageRating:F2}").AlignCenter().FontColor(Colors.Green.Darken1).Bold();
                        table.Cell().Padding(8).Text(meal.ReviewsCount.ToString()).AlignCenter();
                    }
                });
            });
        }

        private void ComposeLowestRatedMeals(IContainer container)
        {
            container.Column(column =>
            {
                column.Item().PaddingBottom(10).Text("⚠️ Jela koja trebaju poboljšanje")
                    .FontSize(16)
                    .Bold()
                    .FontColor(Colors.Red.Darken1);

                column.Item().Table(table =>
                {
                    table.ColumnsDefinition(columns =>
                    {
                        columns.RelativeColumn(3);
                        columns.RelativeColumn(1);
                        columns.RelativeColumn(1);
                    });

                    table.Header(header =>
                    {
                        header.Cell().Background(Colors.Red.Lighten3).Padding(8).Text("Naziv jela").Bold();
                        header.Cell().Background(Colors.Red.Lighten3).Padding(8).Text("Ocjena").Bold();
                        header.Cell().Background(Colors.Red.Lighten3).Padding(8).Text("Recenzije").Bold();
                    });

                    foreach (var meal in _data.LowestRatedMeals.Take(5))
                    {
                        table.Cell().Padding(8).Text(meal.MealName);
                        table.Cell().Padding(8).Text($"⭐ {meal.AverageRating:F2}").AlignCenter().FontColor(Colors.Red.Darken1).Bold();
                        table.Cell().Padding(8).Text(meal.ReviewsCount.ToString()).AlignCenter();
                    }
                });
            });
        }

        private void ComposeFooter(IContainer container)
        {
            container.AlignCenter().Text(text =>
            {
                text.Span("Stranica ");
                text.CurrentPageNumber();
                text.Span(" od ");
                text.TotalPages();
            });
        }
    }
}
