package hr.foi.air.ws.request_handlers.MenuHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.DailyMenu
import hr.foi.air.ws.network.MenuService
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class GetDailyMenusRequestHandler(
    private val date: String,
    private val mealType: String
) : TemplateRequestHandler<DailyMenu>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<DailyMenu>> {
        val service: MenuService = NetworkService.menuService
        return service.getDailyMenus(date, mealType)
    }
}