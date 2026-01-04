package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class NutritionalValue(
    @SerializedName("calories") val calories: Double? = null,
    @SerializedName("protein") val protein: Double? = null,
    @SerializedName("fat") val fat: Double? = null
)
