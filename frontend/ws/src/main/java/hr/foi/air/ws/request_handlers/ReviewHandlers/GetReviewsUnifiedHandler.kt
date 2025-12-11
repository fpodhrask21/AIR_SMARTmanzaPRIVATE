package hr.foi.air.ws.request_handlers.ReviewHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call
/*
class GetReviewsUnifiedHandler(
    private val mealId: Int,
    private val sortId: Int
) : TemplateRequestHandler<Review>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<Review>> {
        val service = NetworkService.reviewService

        return if (sortId == 0)
            service.getReviews(mealId)
        else
            service.getReviewsSorted(mealId, sortId)
    }
}*/
