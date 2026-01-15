package hr.foi.air.ws.network

import hr.foi.air.ws.models.RecommendedMealDto
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RecommendationService {

    // BASE_URL već završava s "/api/"
    // Controller ruta: api/Recommendation/personalized/{studentId}
    @GET("Recommendation/personalized/{studentId}")
    fun getPersonalizedRecommendations(
        @Path("studentId") studentId: Int,
        @Query("date") date: String? = null,
        @Query("mealType") mealType: String? = null
    ): Call<List<RecommendedMealDto>>
}
