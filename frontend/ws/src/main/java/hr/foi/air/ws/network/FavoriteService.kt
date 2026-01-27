package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.POST
import retrofit2.http.Query

interface FavoriteService {

    // GET /api/favorites?userId=123
    // Backend vraća SuccessfulResponseBody<Meal> gdje je data = lista Meal
    @GET("favorites")
    suspend fun getFavorites(@Query("userId") userId: Int): SuccessfulResponseBody<Meal>


    // POST /api/favorites/{mealId}?userId=123
    @POST("favorites/{mealId}")
    suspend fun addFavorite(
        @Path("mealId") mealId: Int,
        @Query("userId") userId: Int
    ): Response<Void>

    // DELETE /api/favorites/{mealId}?userId=123
    @DELETE("favorites/{mealId}")
    suspend fun deleteFavorite(
        @Path("mealId") mealId: Int,
        @Query("userId") userId: Int
    ): Response<Void>
}
