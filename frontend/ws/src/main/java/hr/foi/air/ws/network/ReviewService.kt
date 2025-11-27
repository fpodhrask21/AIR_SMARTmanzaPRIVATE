package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

interface ReviewService {
    //GET POST PUT DELETE
    @GET("review/{mealId}")
    fun getReviews(@Path("mealId") mealId: Int) : Call<SuccessfulResponseBody<Review>>
}