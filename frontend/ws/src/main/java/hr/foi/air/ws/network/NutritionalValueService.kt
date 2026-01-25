package hr.foi.air.ws.network

import hr.foi.air.ws.models.IngredientAnalysisRequest
import hr.foi.air.ws.models.NutritionalValue
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface NutritionalValueService {

    @POST("NutritionalValue/analyze-ingredients")
    fun analyzeIngredients(@Body req: IngredientAnalysisRequest): Call<NutritionalValue>
}
