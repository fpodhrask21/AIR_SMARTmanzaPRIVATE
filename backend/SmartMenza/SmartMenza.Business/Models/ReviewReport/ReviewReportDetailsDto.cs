using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.ReviewReport
{
    public class ReviewReportDetailsDto
    {
        public int Id { get; set; }
        public int ReviewId { get; set; }

        public int ReporterUserId { get; set; }
        public string ReporterName { get; set; } = string.Empty;

        public string Reason { get; set; } = string.Empty;
        public DateTime CreatedAt { get; set; }

        public bool IsResolved { get; set; }

        public string Comment  { get; set; } = string.Empty;
    }
}
