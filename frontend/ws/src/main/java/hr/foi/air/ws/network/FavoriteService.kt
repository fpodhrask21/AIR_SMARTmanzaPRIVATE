package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import retrofit2.Call
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path


interface FavoriteService {
    @GET("favorites/{userId}")
    fun getFavorites(@Path("userId") userId: Int): Call<SuccessfulResponseBody<com.google.gson.JsonElement>>
    @DELETE("favorites/{userId}/{mealId}")
    fun deleteFavorite(@Path("userId") userId: Int, @Path("mealId") mealId: Int
    ): Call<Unit>
}