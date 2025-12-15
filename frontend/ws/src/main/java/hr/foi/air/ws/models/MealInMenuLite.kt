package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class MealInMenuLite(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("category") val category: String? = null
)