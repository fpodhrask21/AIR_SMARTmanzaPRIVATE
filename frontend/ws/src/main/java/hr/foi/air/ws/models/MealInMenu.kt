package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class MealInMenu(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("imageUrl") val imageUrl: String? = null,
    @SerializedName("category") val category: String? = null,
    @SerializedName("calories") val calories: Int? = null,
    @SerializedName("proteins") val proteins: Int? = null,
    @SerializedName("averageRating") val averageRating: Double? = null,
    @SerializedName("reviewCount") val reviewCount: Int? = null
)



