package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ReviewService {
    //GET POST PUT DELETE
    @GET("review/{mealId}")
    suspend fun getReviews(@Path("mealId") mealId: Int): SuccessfulResponseBody<Review>

    @GET("review/{mealId}/sorted/{sortId}")
    suspend fun getReviewsSorted(@Path("mealId") mealId: Int, @Path("sortId") sortId: Int): SuccessfulResponseBody<Review>

    @POST("review")
    suspend fun createReview(@Body body: ReviewCreate): SuccessfulResponseBody<Review>

    @PUT("review/{reviewId}")
    suspend fun updateReview(@Path("reviewId") reviewId: Int, @Body body: ReviewCreate): SuccessfulResponseBody<Review>

    @DELETE("review/{mealId}/{userId}")
    suspend fun deleteReview(@Path("mealId") mealId: Int, @Path("userId") userId: Int): SuccessfulResponseBody<Any>
}