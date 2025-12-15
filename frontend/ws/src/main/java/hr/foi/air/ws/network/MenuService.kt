package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.DailyMenu
import hr.foi.air.ws.models.MenuCatalogItem
import retrofit2.Call
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MenuService {

    @GET("Menu/daily")
    fun getDailyMenus(
        @Query("date") date: String,
        @Query("mealType") mealType: String
    ): Call<SuccessfulResponseBody<DailyMenu>>

    @GET("Menu/catalog")
    fun getMenuCatalog(): Call<SuccessfulResponseBody<MenuCatalogItem>>

    @DELETE("Menu/{id}")
    fun deleteMenu(
        @Path("id") menuId: Int
    ): Call<SuccessfulResponseBody<Any>>
}
