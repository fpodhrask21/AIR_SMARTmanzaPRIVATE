package hr.foi.air.ws.request_handlers.MenuHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MenuCatalogItem
import hr.foi.air.ws.network.MenuService
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class GetMenuCatalogRequestHandler() : TemplateRequestHandler<MenuCatalogItem>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<MenuCatalogItem>> {
        val service: MenuService = NetworkService.menuService
        return service.getMenuCatalog()
    }
}