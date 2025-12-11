package hr.foi.air.ws.request_handlers.ReportHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Report
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call
/*
class PutReportRequestHandler (
    private val reportId: Int
) : TemplateRequestHandler<Report>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<Report>> {
        val service = NetworkService.reportService
        return service.rejectReviewReport(reportId)
    }
}*/