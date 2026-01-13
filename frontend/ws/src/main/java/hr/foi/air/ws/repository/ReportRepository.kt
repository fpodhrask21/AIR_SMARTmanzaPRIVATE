package hr.foi.air.ws.repository

import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report
import hr.foi.air.ws.network.ReportService
import hr.foi.air.ws.repository.interfaces.IReportRepository

// Data Layer – implementation
class ReportRepository(
    private val reportService: ReportService
) : IReportRepository {

    override suspend fun getReportsForReview(reviewId: Int): List<Report> {
        val response = reportService.getReviewReports()
        return response.data.toList()
    }

    override suspend fun getPendingReports(): List<Report> {
        val response = reportService.getPendingReviewReports()
        return response.data.toList()
    }

    override suspend fun getReportById(reportId: Int): Report? {
        val response = reportService.getReviewReportById(reportId)
        return response.data.firstOrNull()
    }

    override suspend fun createReport(body: CreateReport) {
        reportService.createReviewReport(body)
    }

    override suspend fun rejectReport(reportId: Int) {
        reportService.rejectReviewReport(reportId)
    }

    override suspend fun resolveReport(reportId: Int) {
        reportService.resolveReviewReport(reportId)
    }
}
