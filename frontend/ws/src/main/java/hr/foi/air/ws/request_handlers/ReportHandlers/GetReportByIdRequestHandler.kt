package hr.foi.air.ws.request_handlers.ReportHandlers

import com.google.gson.Gson
import hr.foi.air.core.network.RequestHandler
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Report
import hr.foi.air.ws.network.NetworkService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/*class GetReportByIdRequestHandler(private val reportId: Int) : RequestHandler<Report> {

    override fun sendRequest(responseListener: ResponseListener<Report>) {
        val service = NetworkService.reportService
        val serviceCall = service.getReviewReportById(reportId)

        serviceCall.enqueue(object : Callback<SuccessfulResponseBody<Report>> {
            override fun onResponse(
                call: Call<SuccessfulResponseBody<Report>>,
                response: Response<SuccessfulResponseBody<Report>>
            ) {
                if (response.isSuccessful) {
                    val body = response.body() as SuccessfulResponseBody<Report>
                    responseListener.onSuccessfulResponse(body)
                } else {
                    val errorResponse = Gson().fromJson(
                        response.errorBody()?.string(),
                        ErrorResponseBody::class.java
                    )
                    responseListener.onErrorResponse(errorResponse)
                }
            }

            override fun onFailure(call: Call<SuccessfulResponseBody<Report>>, t: Throwable) {
                responseListener.onNetworkFailure(t)
            }
        })
    }
}*/