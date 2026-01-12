package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.RecommendationRequest
import hr.foi.air.ws.models.RecommendedMeal
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface RecommendationService {

    @POST("Recommendation")
    fun getRecommendations(
        @Body request: RecommendationRequest
    ): Call<SuccessfulResponseBody<RecommendedMeal>>

    @GET("Recommendation/personalized/{studentId}")
    fun getPersonalizedRecommendations(
        @Path("studentId") studentId: Int
    ): Call<SuccessfulResponseBody<RecommendedMeal>>
}
