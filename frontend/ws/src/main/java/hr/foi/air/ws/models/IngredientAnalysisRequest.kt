package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class IngredientAnalysisRequest(
    @SerializedName("ingredientsText") val ingredientsText: String
)
