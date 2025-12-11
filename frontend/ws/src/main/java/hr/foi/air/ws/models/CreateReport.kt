package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class CreateReport (
    @SerializedName("reviewId") val reviewId: Int,
    @SerializedName("reporterUserId") val reporterUserId: Int,
    @SerializedName("reason") val reason: String
)