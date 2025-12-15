package hr.foi.air.smartmenza.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.DailyMenu
import hr.foi.air.ws.request_handlers.MenuHandlers.GetDailyMenusRequestHandler

class DailyMenuViewModel : ViewModel() {

    val dailyMenus = MutableLiveData<List<DailyMenu>>()
    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()

    fun loadDailyMenus(date: String, mealType: String) {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetDailyMenusRequestHandler(date, mealType)

        handler.sendRequest(object : ResponseListener<DailyMenu> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<DailyMenu>) {
                isLoading.postValue(false)
                dailyMenus.postValue(response.data.toList())
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(error.message ?: "Imamo problema s dohvaćanjem menija.")
            }

            override fun onNetworkFailure(t: Throwable) {
                isLoading.postValue(false)
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            }
        })
    }
}
