using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Business.Models.ReviewReport;
using SmartMenza.Business.Services.ReviewReport;
using System.Composition;

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class ReviewReportController : ControllerBase
    {
        private readonly IReviewReportService _reviewReportService;

        public ReviewReportController(IReviewReportService reviewReportService)
        {
            _reviewReportService = reviewReportService;
        }

        [HttpGet]
        public async Task<ActionResult<List<ReviewReportDetailsDto>>> GetAllReports()
        {
            var reports = await _reviewReportService.GetAllReportsAsync();

            return Ok(new SuccessfulResponseBody<ReviewReportDetailsDto>(reports));
        }


        [HttpGet("{reportId}")]
        public async Task<ActionResult<ReviewReportDetailsDto>> GetReportById(int reportId)
        {
            var report = await _reviewReportService.GetReportByIdAsync(reportId);
            if (report == null)
            {
                return NotFound(new { message = "Report not found." });
            }

            return Ok(new SuccessfulResponseBody<ReviewReportDetailsDto>(report));
        }

        [HttpPost]
        public async Task<ActionResult<ReviewReportDetailsDto>> CreateReport([FromBody] ReviewReportCreateDto reportDto)
        {
            var createdReport = await _reviewReportService.CreateReportAsync(reportDto);

            if (createdReport == null)
            {
                return BadRequest(new { message = "Failed to create report. Check if review exists or if data are valid" });
            }

            return Ok(new SuccessfulResponseBody<ReviewReportDetailsDto>(createdReport));
        }

        [HttpGet("pending")]
        public async Task<ActionResult<List<ReviewReportDetailsDto>>> GetPendingReports()
        {
            var reports = await _reviewReportService.GetPendingReportsAsync();

            return Ok(new SuccessfulResponseBody<ReviewReportDetailsDto>(reports));
        }

        [HttpPut("{reportId}/reject")]
        public async Task<ActionResult> RejectReport(int reportId)
        {
            var success = await _reviewReportService.RejectReportAsync(reportId);

            if (!success)
            {
                return NotFound(new { message = "Report not found." });
            }

            return Ok(new
            {
                success = true,
                message = "Report rejected"
            });
        }

        [HttpPut("{reportId}/resolve")]
        public async Task<ActionResult> AcceptReport(int reportId)
        {
            var success = await _reviewReportService.ResolveReportAsync(reportId);

            if (!success)
            {
                return NotFound(new { message = "Report not found." });
            }

            return Ok(new
            {
                success = true,
                message = "Report accepted and review removed"
            });
        }
    }
}
