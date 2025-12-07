using SmartMenza.Business.Models.Review;
using SmartMenza.Business.Models.ReviewReport;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.ReviewReport
{
    public interface IReviewReportService
    {
        // Create report
        Task<ReviewReportDetailsDto> CreateReportAsync(ReviewReportCreateDto dto);

        // Get all pending reports (for admin panel)
        Task<IReadOnlyList<ReviewReportDetailsDto>> GetAllReportsAsync();

        // Get single report by id
        Task<ReviewReportDetailsDto> GetReportByIdAsync(int reportId);

        // Get reports for specific review
        Task<IReadOnlyList<ReviewReportDetailsDto>> GetPendingReportsAsync();

        // Resolve = report valid -> take action (for now: delete report)
        Task<bool> ResolveReportAsync(int reportId);

        // Reject = invalid -> just delete report
        Task<bool> RejectReportAsync(int reportId);
    }
}
