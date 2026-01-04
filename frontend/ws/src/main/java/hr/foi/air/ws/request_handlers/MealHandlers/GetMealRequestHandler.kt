package hr.foi.air.ws.request_handlers.MealHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import hr.foi.air.ws.network.MealService
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class GetMealRequestHandler(
    private val mealId: Int
) : TemplateRequestHandler<Meal>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<Meal>> {
        val service: MealService = NetworkService.mealService
        return service.getMeal(mealId)
    }
}