package hr.foi.air.ws.request_handlers.ReviewHandlers

import com.google.gson.Gson
import hr.foi.air.core.network.RequestHandler
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.network.NetworkService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class GetReviewRequestHandler(private val mealId: Int) : RequestHandler<Review> {
    override fun sendRequest(responseListener: ResponseListener<Review>) {
        val service = NetworkService.reviewService
        val serviceCall = service.getReviews(mealId)

        serviceCall.enqueue(object : Callback<SuccessfulResponseBody<Review>> {
            override fun onResponse(
                call: Call<SuccessfulResponseBody<Review>>,
                response: Response<SuccessfulResponseBody<Review>>
            ) {
                if (response.isSuccessful) {
                    val body = response.body() as SuccessfulResponseBody<Review>
                    responseListener.onSuccessfulResponse(body)
                }
                else {
                    val errorResponse = Gson().fromJson(
                        response.errorBody()?.string(),
                        ErrorResponseBody::class.java)
                        responseListener.onErrorResponse(errorResponse)
                }
            }

            override fun onFailure(call: Call<SuccessfulResponseBody<Review>>, t: Throwable) {
                responseListener.onNetworkFailure(t)
            }
        })
    }
}