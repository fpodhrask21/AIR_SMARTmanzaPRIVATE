using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.ReviewReport
{
    public class ReviewReportCreateDto
    {
        [Required]
        [Range(1, int.MaxValue)]
        public int ReviewId { get; set; }

        [Required]
        [Range(1, int.MaxValue)]
        public int ReporterUserId { get; set; }

        [Required]
        public string Reason { get; set; } = string.Empty;
    }
}
