package hr.foi.air.ws.request_handlers.ReviewHandlers

import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.network.NetworkService
import retrofit2.Call
/*
class DeleteReviewRequestHandler(
    private val mealId: Int,
    private val userId: Int) : TemplateRequestHandler<Any>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<Any>> {
        val service = NetworkService.reviewService
        return service.deleteReview(mealId, userId)
    }
}*/