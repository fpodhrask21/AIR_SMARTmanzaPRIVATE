using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using SmartMenza.Business.Models.ResponseWrappers;
using SmartMenza.Business.Models.Statistics;
using SmartMenza.Business.Services.Statistics;

namespace SmartMenza.API.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class StatisticsController : ControllerBase
    {
        private readonly IStatisticsService _statisticsService;
        private readonly IStatisticsExportService _statisticsExportService;

        public StatisticsController(IStatisticsService statisticsService, IStatisticsExportService statisticsExportService)
        {
            _statisticsService = statisticsService;
            _statisticsExportService = statisticsExportService;
        }

        //najpopularnija jela (po broju recenzija)
        [HttpGet("most-reviewed")]
        public async Task<IActionResult> GetMostReviewedMeals()
        {
            var result = await _statisticsService.GetMostReviewedMealsAsync();

            return Ok(new SuccessfulResponseBody<MostReviewedMealsStatisticsDto>(result));
        }


        //top 5 najbolje ocijenjena jela
        [HttpGet("top-rated")]
        public async Task<IActionResult> GetTopRatedMeals()
        {
            var result = await _statisticsService.GetTopRatedMealsAsync();

            return Ok(new SuccessfulResponseBody<RatedMealDto>(result));
        }

        //top 5 najgore ocijenjena jela
        [HttpGet("worst-rated")]
        public async Task<IActionResult> GetWorstRatedMeals()
        {
            var result = await _statisticsService.GetWorstRatedMealsAsync();

            return Ok(new SuccessfulResponseBody<RatedMealDto>(result));
        }

        //“Problematična jela”jela s:niskom prosječnom ocjenom, velikim brojem recenzija
        [HttpGet("problematic-meals")]
        public async Task<IActionResult> GetProblematicMeals()
        {
            var result = await _statisticsService.GetMostProblematicMealAsync();

            return Ok(new SuccessfulResponseBody<ProblematicMealDto>(result));
        }

        //Export podataka u pdf
        [HttpGet("export/pdf")]//?from=2024-12-01&to=2024-12-29
        public async Task<IActionResult> ExportStatistics(DateTime from, DateTime to)
        {
            if (from > to)
                return BadRequest("'from' ne može biti veći od 'to'");

            if ((to - from).TotalDays > 365)
                return BadRequest("Period ne može biti duži od 365 dana");

            var pdfBytes = await _statisticsExportService.ExportStatisticsPdfAsync(from, to);

            return File(pdfBytes, "application/pdf", "statistics.pdf");
        }

        //najfavoriziranija jela
        //prosječna ocjena jela
    }
}
