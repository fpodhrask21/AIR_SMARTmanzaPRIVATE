package hr.foi.air.ws.repository.interfaces

import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report

interface IReportRepository {

    suspend fun getReportsForReview(reviewId: Int): List<Report>

    suspend fun getPendingReports(): List<Report>

    suspend fun getReportById(reportId: Int): Report?

    suspend fun createReport(body: CreateReport)

    suspend fun rejectReport(reportId: Int)

    suspend fun resolveReport(reportId: Int)
}
