package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.DailyMenu
import hr.foi.air.ws.models.MenuDetails
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MenuService {

    @GET("api/menu/daily")
    fun getDailyMenus(
        @Query("date") date: String,
        @Query("mealType") mealType: String
    ): Call<SuccessfulResponseBody<Array<DailyMenu>>>

    @GET("api/menu/{id}")
    fun getMenuDetails(
        @Path("id") menuId: Int
    ): Call<SuccessfulResponseBody<MenuDetails>>
}
