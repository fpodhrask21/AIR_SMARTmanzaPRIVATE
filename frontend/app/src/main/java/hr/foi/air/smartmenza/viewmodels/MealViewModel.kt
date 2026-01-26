package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import hr.foi.air.ws.request_handlers.MealHandlers.GetMealRequestHandler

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

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(error.message ?: "Greška pri dohvaćanju jela.")
            }

            override fun onNetworkFailure(t: Throwable) {
                isLoading.postValue(false)
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            }
        })
    }
}

