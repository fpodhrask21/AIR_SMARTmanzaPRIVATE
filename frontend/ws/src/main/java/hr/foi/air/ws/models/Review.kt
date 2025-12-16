package hr.foi.air.ws.models

import android.R
import com.google.gson.annotations.SerializedName

data class Review(
    @SerializedName("id") var id: Int? = null,
    @SerializedName("date") var date: String? = null,
    @SerializedName("comment") var comment: String? = null,
    @SerializedName("rating") var rating: Int? = null,
    @SerializedName("userId") var userId: Int? = null,
    @SerializedName("firstName") var firstName: String? = null,
    @SerializedName("lastName") var lastName: String? = null,
    @SerializedName("mealId") var mealId: Int? = null,
    @SerializedName("mealName") var mealName: String? = null,
    @SerializedName("isHidden") var isHidden: Boolean? = null
)