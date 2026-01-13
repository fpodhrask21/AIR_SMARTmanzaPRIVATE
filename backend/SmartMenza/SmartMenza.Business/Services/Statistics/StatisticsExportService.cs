using SmartMenza.Business.Documents;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Statistics
{
    public class StatisticsExportService : IStatisticsExportService
    {
        private readonly IStatisticsService _statisticsService;

        public StatisticsExportService(IStatisticsService statisticsService)
        {
            _statisticsService = statisticsService;
        }

        public async Task<byte[]> ExportStatisticsPdfAsync(DateTime from, DateTime to)
        {
            // 1️⃣ Dohvati podatke
            var statistics = await _statisticsService.GetExportStatisticsAsync(from, to);

            // 2️⃣ Generiraj PDF (QuestPDF)
            var pdf = new StatisticsPdfDocument(statistics);
            return pdf.GeneratePdf();
        }
    }
}
