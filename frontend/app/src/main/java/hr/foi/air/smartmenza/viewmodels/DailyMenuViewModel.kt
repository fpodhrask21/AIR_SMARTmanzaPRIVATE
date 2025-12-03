package hr.foi.air.smartmenza.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.DailyMenu
import hr.foi.air.ws.models.MenuDetails
import hr.foi.air.ws.request_handlers.GetDailyMenusRequestHandler
import hr.foi.air.ws.request_handlers.GetMenuDetailsRequestHandler
import android.util.Log

class DailyMenuViewModel : ViewModel() {

    val dailyMenus = MutableLiveData<List<DailyMenu>>()
    val selectedMenuDetails = MutableLiveData<MenuDetails?>()

    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()

    fun loadDailyMenus(date: String, mealType: String) {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetDailyMenusRequestHandler(date, mealType)

        handler.sendRequest(object : ResponseListener<DailyMenu> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<DailyMenu>) {
                isLoading.postValue(false)

                // Pretpostavka: SuccessfulResponseBody ima polje "data" tipa List<DailyMenu>
                val menus: List<DailyMenu> = response.data.toList()
                dailyMenus.postValue(menus)
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(
                    error.message ?: "Imamo problema s dohvaćanjem menija."
                )
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("DailyMenu", "Network failure,", t)
                isLoading.postValue(false)
                errorMessage.postValue(
                    "Provjerite internetsku vezu i pokušajte ponovno."
                )
            }
        })
    }

    fun loadMenuDetails(menuId: Int) {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetMenuDetailsRequestHandler(menuId)

        handler.sendRequest(object : ResponseListener<MenuDetails> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<MenuDetails>) {
                isLoading.postValue(false)

                // Ako backend vraća listu detalja → uzmi prvi (ili jedini)
                val list: List<MenuDetails> = response.data.toList()
                selectedMenuDetails.postValue(list.firstOrNull())
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue("Nije moguće učitati detalje menija.")
            }

            override fun onNetworkFailure(t: Throwable) {
                isLoading.postValue(false)
                errorMessage.postValue(
                    "Greška mreže prilikom učitavanja detalja menija."
                )
            }
        })
    }

    fun clearSelectedMenu() {
        selectedMenuDetails.value = null
    }
}