package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MenuCatalogItem
import hr.foi.air.ws.request_handlers.GetMenuCatalogRequestHandler

class MenuCatalogViewModel : ViewModel() {

    private var allMenus: List<MenuCatalogItem> = emptyList()

    val filteredMenus = MutableLiveData<List<MenuCatalogItem>>()
    val searchQuery = MutableLiveData<String>("")

    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()

    fun loadMenuCatalog() {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetMenuCatalogRequestHandler()

        handler.sendRequest(object : ResponseListener<MenuCatalogItem> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<MenuCatalogItem>) {
                isLoading.postValue(false)

                val list = response.data.toList()
                allMenus = list
                applyFilter(searchQuery.value ?: "")
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                // koristi error_message ako postoji (obično je korisniji od message)
                val msg = error.error_message.ifBlank { error.message }
                errorMessage.postValue(msg.ifBlank { "Imamo problema s dohvaćanjem menija." })
            }

            override fun onNetworkFailure(t: Throwable) {
                isLoading.postValue(false)
                // ako je HTTP fallback iz handlera, prikazat će "HTTP 500 - ..."
                errorMessage.postValue(t.message ?: "Provjerite internetsku vezu i pokušajte ponovno.")
            }

        })
    }

    fun setSearchQuery(q: String) {
        searchQuery.value = q
        applyFilter(q)
    }

    private fun applyFilter(q: String) {
        val query = q.trim().lowercase()
        if (query.isBlank()) {
            filteredMenus.postValue(allMenus)
            return
        }

        val filtered = allMenus.filter { item ->
            (item.summary ?: "").lowercase().contains(query)
        }
        filteredMenus.postValue(filtered)
    }
}
