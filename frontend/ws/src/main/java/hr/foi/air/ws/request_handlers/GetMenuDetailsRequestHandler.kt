package hr.foi.air.ws.request_handlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MenuDetails
import hr.foi.air.ws.network.MenuService
import hr.foi.air.ws.network.NetworkService
import retrofit2.Call

class GetMenuDetailsRequestHandler(
    private val menuId: Int
) : TemplateRequestHandler<MenuDetails>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<MenuDetails>> {
        val service: MenuService = NetworkService.menuService
        return service.getMenuDetails(menuId)
    }
}