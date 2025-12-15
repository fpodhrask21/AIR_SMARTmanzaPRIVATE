package hr.foi.air.smartmenza.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Log
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MenuCatalogItem
import hr.foi.air.ws.request_handlers.MenuHandlers.GetMenuCatalogRequestHandler

class MenuCatalogViewModel : ViewModel() {

    val menus = MutableLiveData<List<MenuCatalogItem>>()

    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()

    fun loadMenuCatalog() {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetMenuCatalogRequestHandler()

        handler.sendRequest(object : ResponseListener<MenuCatalogItem> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<MenuCatalogItem>) {
                isLoading.postValue(false)
                menus.postValue(response.data.toList())
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(error.error_message.ifBlank { error.message })
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("MenuCatalog", "Network failure", t)
                isLoading.postValue(false)
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            }
        })
    }
}

