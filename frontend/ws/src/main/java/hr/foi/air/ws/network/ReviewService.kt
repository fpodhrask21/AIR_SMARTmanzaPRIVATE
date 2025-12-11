package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ReviewService {
    //GET POST PUT DELETE
    @GET("review/{mealId}")
    fun getReviews(@Path("mealId") mealId: Int): Call<SuccessfulResponseBody<Review>>

    @GET("review/{mealId}/{sortId}")
    fun getReviewsSorted(@Path("mealId") mealId: Int, @Path("sortId") sortId: Int): Call<SuccessfulResponseBody<Review>>

    @POST("review")
    fun createReview(@Body body: ReviewCreate): Call<SuccessfulResponseBody<Review>>

    @PUT("review/{reviewId}")
    fun updateReview(@Path("reviewId") reviewId: Int, @Body body: ReviewCreate): Call<SuccessfulResponseBody<Review>>

    @DELETE("review/{mealId}/{userId}")
    fun deleteReview(@Path("mealId") mealId: Int, @Path("userId") userId: Int): Call<SuccessfulResponseBody<Any>>
}