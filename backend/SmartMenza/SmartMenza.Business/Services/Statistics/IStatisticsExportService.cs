using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Statistics
{
    public interface IStatisticsExportService
    {
        Task<byte[]> ExportStatisticsPdfAsync(DateTime from, DateTime to);
    }
}
