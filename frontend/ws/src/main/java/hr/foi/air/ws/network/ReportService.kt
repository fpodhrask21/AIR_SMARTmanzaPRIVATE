package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ReportService {

    @GET("RevireReport/{reviewId}")
    fun getReviewReports(): Call<SuccessfulResponseBody<Report>>

    @GET("ReviewReport/{reportId}")
    fun getReviewReportById(@Path("reportId") reportId: Int): Call<SuccessfulResponseBody<Report>>

    @GET("ReviewReport/pending")
    fun getPendingReviewReports(): Call<SuccessfulResponseBody<Report>>

    @POST("ReviewReport")
    fun createReviewReport(@Body report: CreateReport): Call<SuccessfulResponseBody<Report>>

    @PUT("ReviewReport/reject/{reportId}")
    fun rejectReviewReport(@Path("reportId") reportId: Int): Call<SuccessfulResponseBody<Report>>

    @PUT("ReviewReport/resolve/{reportId}")
    fun resolveReviewReport(@Path("reportId") reportId: Int): Call<SuccessfulResponseBody<Report>>
}