package hr.foi.air.ws.request_handlers.ReportHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call
/*
class PostReportRequestHandler(
    private val body: CreateReport
) : TemplateRequestHandler<Report>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<Report>> {
        val service = NetworkService.reportService
        return service.createReviewReport(body)
    }
}*/