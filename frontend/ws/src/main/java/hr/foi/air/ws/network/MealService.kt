package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import hr.foi.air.ws.models.MealInMenu
import retrofit2.Call
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Path

interface MealService {
    @GET("Meal/{mealId}")
    fun getMeal(@Path("mealId") mealId: Int): Call<SuccessfulResponseBody<Meal>>

    @GET("Meal/catalog")
    fun getMealCatalog(): Call<SuccessfulResponseBody<MealInMenu>>

    @DELETE("Meal/{mealId}")
    fun deleteMeal(
        @Path("mealId") mealId: Int
    ): Call<SuccessfulResponseBody<String>>
}
