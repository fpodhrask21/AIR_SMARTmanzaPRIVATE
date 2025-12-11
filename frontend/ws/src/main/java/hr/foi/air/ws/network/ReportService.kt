package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ReportService {

    @GET("ReviewReport")
    suspend fun getReviewReports(): SuccessfulResponseBody<Report>

    @GET("ReviewReport/{reportId}")
    suspend fun getReviewReportById(@Path("reportId") reportId: Int): SuccessfulResponseBody<Report>

    @GET("ReviewReport/pending")
    suspend fun getPendingReviewReports(): SuccessfulResponseBody<Report>

    @POST("ReviewReport")
    suspend fun createReviewReport(@Body report: CreateReport): SuccessfulResponseBody<Report>

    @PUT("ReviewReport/reject/{reportId}")
    suspend fun rejectReviewReport(@Path("reportId") reportId: Int): SuccessfulResponseBody<Report>

    @PUT("ReviewReport/resolve/{reportId}")
    suspend fun resolveReviewReport(@Path("reportId") reportId: Int): SuccessfulResponseBody<Report>
}