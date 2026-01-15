package hr.foi.air.ws.request_handlers.favorites_handlers

import com.google.gson.JsonElement
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class GetFavoritesRequestHandler(private val userId: Int) : TemplateRequestHandler<JsonElement>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<JsonElement>> {
        return NetworkService.favoriteService.getFavorites(userId)
    }
}