package hr.foi.air.ws.request_handlers.MenuHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class DeleteMenuRequestHandler(
    private val menuId: Int) : TemplateRequestHandler<Any>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<Any>> {
        val service = NetworkService.menuService
        return service.deleteMenu(menuId)
    }
}