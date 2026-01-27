package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class UpdateUserBody(
    @SerializedName("firstName") val firstName: String,
    @SerializedName("lastName") val lastName: String,
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String? = null
)
