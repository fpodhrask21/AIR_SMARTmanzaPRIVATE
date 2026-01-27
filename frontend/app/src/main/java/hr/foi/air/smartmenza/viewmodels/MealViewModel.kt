package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.MealHandlers.GetMealRequestHandler
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {

    val meal = MutableLiveData<Meal?>()
    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()

    fun loadMeal(mealId: Int) {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetMealRequestHandler(mealId)

        handler.sendRequest(object : ResponseListener<Meal> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Meal>) {
                isLoading.postValue(false)
                val firstMeal = response.data.firstOrNull()
                meal.postValue(firstMeal)
                Log.d("backend", "Loaded meal: $firstMeal")
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(response.message ?: "Greška pri dohvaćanju jela.")
            }

            override fun onNetworkFailure(t: Throwable) {
                isLoading.postValue(false)
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            }
        })
    }

    /**
     * Toggle favorita za trenutno učitano jelo.
     * Rješava:
     * - isFavorite: Boolean?  -> koristimo (== true)
     * - id: Int?              -> guard (?: return)
     */
    fun toggleFavorite(userId: Int) {
        val current = meal.value ?: return
        val mealId = current.id ?: return   // Int? -> Int (ako je null, nema smisla)

        val currentlyFavorite = (current.isFavorite == true) // Boolean? -> Boolean

        isLoading.value = true
        errorMessage.value = null

        viewModelScope.launch {
            Log.d("FavoritesVM", "▶️ toggleFavorite START | mealId=$mealId userId=$userId")

            isLoading.postValue(true)

            try {
                Log.d("FavoritesVM", "currentlyFavorite = $currentlyFavorite")

                val response = if (currentlyFavorite) {
                    Log.d("FavoritesVM", "➡️ Calling DELETE /favorites | mealId=$mealId userId=$userId")
                    NetworkService.favoriteService.deleteFavorite(mealId, userId)
                } else {
                    Log.d("FavoritesVM", "➡️ Calling POST /favorites | mealId=$mealId userId=$userId")
                    NetworkService.favoriteService.addFavorite(mealId, userId)
                }

                Log.d("FavoritesVM", "⬅️ HTTP response received")
                Log.d("FavoritesVM", "code=${response.code()} successful=${response.isSuccessful}")

                if (response.isSuccessful) {
                    Log.d(
                        "FavoritesVM",
                        "✅ Success – toggling favorite locally to ${!currentlyFavorite}"
                    )

                    meal.postValue(
                        current.copy(isFavorite = !currentlyFavorite)
                    )
                } else {
                    val errorBody = response.errorBody()?.string()
                    Log.e(
                        "FavoritesVM",
                        "❌ Backend error | code=${response.code()} body=$errorBody"
                    )
                    errorMessage.postValue("Greška pri spremanju favorita.")
                }

            } catch (e: Exception) {
                Log.e(
                    "FavoritesVM",
                    "💥 Exception during favorite request",
                    e
                )
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            } finally {
                Log.d("FavoritesVM", "⏹ toggleFavorite END")
                isLoading.postValue(false)
            }
        }
    }
}
