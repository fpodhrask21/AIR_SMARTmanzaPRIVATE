package hr.foi.air.ws.request_handlers.favoritesHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import java.io.IOException

class GetFavoritesRequestHandler(private val userId: Int) {
    suspend fun getFavorites(): SuccessfulResponseBody<Meal> {
        return NetworkService.favoriteService.getFavorites(userId)
    }

    fun sendRequest(responseListener: ResponseListener<Meal>) {
        // Launch a coroutine to handle the network request on a background thread.
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Directly call the suspend function.
                val response = getFavorites()
                withContext(Dispatchers.Main) {
                    responseListener.onSuccessfulResponse(response)
                }
            } catch (e: Exception) {
                // Handle potential exceptions, like network errors.
                withContext(Dispatchers.Main) {
                    // You can check for specific exception types if needed.
                    if (e is IOException) {
                        responseListener.onNetworkFailure(e)
                    } else {
                        val errorResponse = ErrorResponseBody(
                            success = false,
                            error_code = -1,
                            error_message = e.message ?: "An unknown error occurred",
                            message = e.message ?: ""
                        )
                    }
                }
            }
        }
    }
}
