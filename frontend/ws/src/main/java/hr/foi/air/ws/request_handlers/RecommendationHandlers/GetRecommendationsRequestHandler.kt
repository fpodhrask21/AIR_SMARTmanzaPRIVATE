package hr.foi.air.ws.request_handlers.RecommendationHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.RecommendationRequest
import hr.foi.air.ws.models.RecommendedMeal
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class GetRecommendationsRequestHandler(
    private val body: RecommendationRequest
) : TemplateRequestHandler<RecommendedMeal>() {

    override fun getServiceCall():
            Call<SuccessfulResponseBody<RecommendedMeal>> {

        return NetworkService.recommendationService
            .getRecommendations(body)
    }
}
