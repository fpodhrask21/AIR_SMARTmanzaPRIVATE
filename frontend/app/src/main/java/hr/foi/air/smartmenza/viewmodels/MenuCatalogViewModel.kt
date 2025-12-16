package hr.foi.air.smartmenza.viewmodels

import DeleteMenuRequestHandler
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Log
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MenuCatalogItem
import hr.foi.air.ws.request_handlers.MenuHandlers.GetMenuCatalogRequestHandler

class MenuCatalogViewModel : ViewModel() {

    val menus = MutableLiveData<List<MenuCatalogItem>>(emptyList())
    val filteredMenus = MutableLiveData<List<MenuCatalogItem>>(emptyList())
    val searchQuery = MutableLiveData("")
    val isLoading = MutableLiveData(false)
    val errorMessage = MutableLiveData<String?>(null)
    val deleteInProgress = MutableLiveData<Boolean>()
    val deleteError = MutableLiveData<String?>()

    fun loadMenuCatalog() {
        isLoading.value = true
        errorMessage.value = null

        val handler = GetMenuCatalogRequestHandler()
        handler.sendRequest(object : ResponseListener<MenuCatalogItem> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<MenuCatalogItem>) {
                isLoading.postValue(false)

                val list = response.data.toList()
                menus.postValue(list)

                applyFilter(list, searchQuery.value.orEmpty())
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                isLoading.postValue(false)
                errorMessage.postValue(
                    error.error_message.ifBlank { error.message }
                )
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("MenuCatalog", "Network failure", t)
                isLoading.postValue(false)
                errorMessage.postValue("Provjerite internetsku vezu i pokušajte ponovno.")
            }
        })
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
        applyFilter(menus.value.orEmpty(), query)
    }

    private fun applyFilter(allMenus: List<MenuCatalogItem>, query: String) {
        val q = query.trim().lowercase()

        if (q.isBlank()) {
            filteredMenus.postValue(allMenus)
            return
        }

        val filtered = allMenus.filter { menu ->
            (menu.meals ?: emptyList()).any { meal ->
                (meal.name ?: "").lowercase().contains(q)
            }
        }

        filteredMenus.postValue(filtered)
    }

    fun deleteMenu(menuId: Int) {
        deleteInProgress.value = true
        deleteError.value = null

        val handler = DeleteMenuRequestHandler(menuId)

        handler.sendRequest(object : ResponseListener<String> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<String>) {
                deleteInProgress.postValue(false)

                val updated = menus.value?.filter { it.menuId != menuId }
                menus.postValue(updated ?: emptyList())
            }

            override fun onErrorResponse(error: ErrorResponseBody) {
                deleteInProgress.postValue(false)
                deleteError.postValue(
                    error.message ?: error.error_message ?: "Meni se ne može obrisati."
                )
            }

            override fun onNetworkFailure(t: Throwable) {
                deleteInProgress.postValue(false)
                deleteError.postValue(
                    "Greška mreže prilikom brisanja menija."
                )
            }
        })
    }


}

