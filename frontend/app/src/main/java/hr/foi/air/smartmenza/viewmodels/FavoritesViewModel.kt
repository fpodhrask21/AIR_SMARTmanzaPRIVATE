package hr.foi.air.smartmenza.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.favoritesHandlers.GetFavoritesRequestHandler
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class FavoritesViewModel : ViewModel() {

    val favorites = MutableLiveData<List<Meal>>(emptyList())
    val isLoading = MutableLiveData(false)
    val errorMessage = MutableLiveData<String?>(null)

    fun loadFavorites(userId: Int) {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetFavoritesRequestHandler(userId)
        handler.sendRequest(object : ResponseListener<Meal> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Meal>) {
                isLoading.postValue(false)
                favorites.postValue((response.data ?: emptyArray()).toList())
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(response.message ?: "Greška pri dohvaćanju favorita.")
            }

            override fun onNetworkFailure(t: Throwable) {
                isLoading.postValue(false)
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            }
        })
    }

    fun removeFavorite(userId: Int, mealId: Int) {
        isLoading.value = true
        errorMessage.value = null

        viewModelScope.launch {
            try {
                val response = NetworkService.favoriteService.deleteFavorite(mealId, userId)

                if (response.isSuccessful) {
                    val current = favorites.value ?: emptyList()
                    favorites.postValue(current.filter { it.id != mealId })
                } else {
                    errorMessage.postValue("Greška pri brisanju favorita.")
                }
            } catch (e: Exception) {
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            } finally {
                isLoading.postValue(false)
            }
        }
    }
}
