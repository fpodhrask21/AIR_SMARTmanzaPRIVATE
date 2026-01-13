package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class Statistics (
    @SerializedName("mealId") var mealId: Int? = null,
    @SerializedName("mealName") var mealName: String? = null,
    @SerializedName("reviewsCount") var totalReviews: Int? = null,
    @SerializedName("averageRating") var averageRating: Double? = null,
)