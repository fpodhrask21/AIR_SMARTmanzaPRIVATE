package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class Meal(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("imageUrl") val imageUrl: String? = null,
    @SerializedName("category") val category: String? = null,

    @SerializedName("nutritionalValue") val nutritionalValue: NutritionalValue? = null,

    @SerializedName("averageRating") val averageRating: Double? = null,
    @SerializedName("reviewsCount") val reviewsCount: Int? = null,

    @SerializedName("myReview") val myReview: Review? = null,
    @SerializedName("isFavorite") val isFavorite: Boolean? = null
)
