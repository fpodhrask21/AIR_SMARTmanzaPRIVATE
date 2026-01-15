package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class RecommendedMealDto(
    @SerializedName("name")
    val name: String,

    @SerializedName("calories")
    val calories: Int,

    @SerializedName("protein")
    val protein: Double,

    // backend: goalMatchPercentage
    @SerializedName("goalMatchPercentage")
    val goalMatchPercentage: Double
)
