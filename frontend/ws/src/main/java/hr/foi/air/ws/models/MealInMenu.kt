package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class MealInMenu(
    @SerializedName("id") var id: Int? = null,
    @SerializedName("name") var name: String? = null,
    @SerializedName("imageUrl") var imageUrl: String? = null,
    @SerializedName("calories") var calories: Int? = null,
    @SerializedName("proteins") var proteins: Int? = null,
    @SerializedName("averageRating") var averageRating: Double? = null,
    @SerializedName("reviewCount") var reviewCount: Int? = null
)
