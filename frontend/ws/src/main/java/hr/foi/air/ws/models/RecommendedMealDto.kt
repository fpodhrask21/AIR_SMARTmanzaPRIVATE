package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class RecommendedMealDto(
    @SerializedName("name")
    val name: String,

    @SerializedName("calories")
    val calories: Int,

    @SerializedName("protein")
    val protein: Double,

    @SerializedName("goalMatchPercentage")
    val goalMatchPercentage: Double,

    @SerializedName("learnedFromPreferences")
    val learnedFromPreferences: Boolean = false,

    @SerializedName("preferenceScore")
    val preferenceScore: Int = 0,

    @SerializedName("hasGoal")
    val hasGoal: Boolean = true
)
