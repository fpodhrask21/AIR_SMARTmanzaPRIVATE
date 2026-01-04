package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MealInMenu
import hr.foi.air.ws.request_handlers.MealHandlers.DeleteMealRequestHandler
import hr.foi.air.ws.request_handlers.MealHandlers.GetMealCatalogRequestHandler

class MealCatalogViewModel : ViewModel() {

    val meals = MutableLiveData<List<MealInMenu>>(emptyList())
    val filteredMeals = MutableLiveData<List<MealInMenu>>(emptyList())
    val searchQuery = MutableLiveData("")
    val isLoading = MutableLiveData(false)
    val errorMessage = MutableLiveData<String?>(null)
    val deleteInProgress = MutableLiveData<Boolean>()
    val deleteError = MutableLiveData<String?>()

    fun loadMealCatalog() {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetMealCatalogRequestHandler()
        handler.sendRequest(object : ResponseListener<MealInMenu> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<MealInMenu>) {
                isLoading.postValue(false)

                val list = response.data.toList()
                meals.postValue(list)

                applyFilter(list, searchQuery.value.orEmpty())
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(
                    error.error_message.ifBlank { error.message }
                )
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("MealCatalog", "Network failure", t)
                isLoading.postValue(false)
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            }
        })
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
        applyFilter(meals.value.orEmpty(), query)
    }

    private fun applyFilter(allMeals: List<MealInMenu>, query: String) {
        val q = query.trim().lowercase()

        if (q.isBlank()) {
            filteredMeals.postValue(allMeals)
            return
        }

        val filtered = allMeals.filter { meal ->
            meal.name
                ?.contains(q, ignoreCase = true)
                ?: false
        }

        filteredMeals.postValue(filtered)
    }

    fun deleteMeal(mealId: Int) {
        deleteInProgress.value = true
        deleteError.value = null

        val handler = DeleteMealRequestHandler(mealId)

        handler.sendRequest(object : ResponseListener<String> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<String>) {
                deleteInProgress.postValue(false)

                val updated = meals.value?.filter { it.id != mealId }
                meals.postValue(updated ?: emptyList())
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                deleteInProgress.postValue(false)
                deleteError.postValue(
                    error.message ?: error.error_message ?: "Jelo se ne može obrisati."
                )
            }

            override fun onNetworkFailure(t: Throwable) {
                deleteInProgress.postValue(false)
                deleteError.postValue(
                    "Greška mreže prilikom brisanja jela."
                )
            }
        })
    }


}
