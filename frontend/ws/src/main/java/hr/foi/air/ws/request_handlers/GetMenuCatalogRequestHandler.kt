package hr.foi.air.ws.request_handlers

import com.google.gson.Gson
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MenuCatalogItem
import hr.foi.air.ws.network.MenuService
import hr.foi.air.ws.network.NetworkService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class GetMenuCatalogRequestHandler {

    fun sendRequest(responseListener: ResponseListener<MenuCatalogItem>) {
        val service: MenuService = NetworkService.menuService
        val call = service.getMenuCatalog()

        call.enqueue(object : Callback<Array<MenuCatalogItem>> {

            override fun onResponse(
                call: Call<Array<MenuCatalogItem>>,
                response: Response<Array<MenuCatalogItem>>
            ) {
                if (response.isSuccessful) {
                    val arr: Array<MenuCatalogItem> = response.body() ?: emptyArray()

                    val wrapped = SuccessfulResponseBody(
                        success = true,
                        message = "OK",
                        data = arr
                    )

                    responseListener.onSuccessfulResponse(wrapped)
                    return
                }

                // HTTP error (4xx/5xx) — pokušaj parsirati ErrorResponseBody iz response-a
                val errorJson = response.errorBody()?.string()

                if (!errorJson.isNullOrBlank()) {
                    try {
                        val parsed = Gson().fromJson(errorJson, ErrorResponseBody::class.java)
                        responseListener.onErrorResponse(parsed)
                        return
                    } catch (_: Exception) {
                        // fallthrough
                    }
                }

                // Ako ne možemo napraviti ErrorResponseBody (nema JSON-a ili ne paše forma),
                // tretiraj kao network failure s jasnom porukom
                responseListener.onNetworkFailure(
                    IllegalStateException("HTTP ${response.code()} - ${response.message()}")
                )
            }

            override fun onFailure(call: Call<Array<MenuCatalogItem>>, t: Throwable) {
                responseListener.onNetworkFailure(t)
            }
        })
    }
}
