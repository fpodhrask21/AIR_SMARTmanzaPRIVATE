package hr.foi.air.ws.request_handlers.MealHandlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class DeleteMealRequestHandler(
    private val mealId: Int
    ) : TemplateRequestHandler<String>() {

        override fun getServiceCall(): Call<SuccessfulResponseBody<String>> {
            val service = NetworkService.mealService
            return service.deleteMeal(mealId)
        }
    }