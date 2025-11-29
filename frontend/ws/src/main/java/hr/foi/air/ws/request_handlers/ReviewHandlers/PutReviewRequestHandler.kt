package hr.foi.air.ws.request_handlers.ReviewHandlers

import hr.foi.air.core.network.RequestHandler
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class PutReviewRequestHandler(
    private val reviewId: Int,
    private val body: ReviewCreate
) : TemplateRequestHandler<Review>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<Review>> {
        val service = NetworkService.reviewService
        return service.updateReview(reviewId, body)
    }
}
