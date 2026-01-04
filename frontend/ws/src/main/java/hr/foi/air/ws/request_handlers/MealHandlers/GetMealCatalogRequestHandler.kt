package hr.foi.air.ws.request_handlers.MealHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.MealInMenu
import hr.foi.air.ws.network.MealService
import hr.foi.air.ws.network.MenuService
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class GetMealCatalogRequestHandler : TemplateRequestHandler<MealInMenu>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<MealInMenu>> {
        val service: MealService = NetworkService.mealService
        return service.getMealCatalog()
    }
}