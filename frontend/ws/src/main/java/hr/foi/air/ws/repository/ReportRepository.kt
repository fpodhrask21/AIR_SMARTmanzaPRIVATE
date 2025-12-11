package hr.foi.air.ws.repository

import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report
import hr.foi.air.ws.network.ReportService

class ReportRepository(private val reportService: ReportService)
 {
    suspend fun getReportsForReview(reviewId: Int): List<Report> {

        val response = reportService.getReviewReports()
        return response.data.toList()
    }

    suspend fun getPendingReports(): List<Report> {
        val response = reportService.getPendingReviewReports()
        return response.data.toList()
    }

    suspend fun getReportById(reportId: Int): Report? {
        val response = reportService.getReviewReportById(reportId)
        return response.data.firstOrNull()
    }

    suspend fun createReport(body: CreateReport) {
        reportService.createReviewReport(body)
    }

    suspend fun rejectReport(reportId: Int) {
        reportService.rejectReviewReport(reportId)
    }

    suspend fun resolveReport(reportId: Int) {
        reportService.resolveReviewReport(reportId)
    }
}
