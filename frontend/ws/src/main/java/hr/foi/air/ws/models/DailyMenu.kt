package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class DailyMenu(
    @SerializedName("menuId") var menuId: Int? = null,
    @SerializedName("date") var date: String? = null,
    @SerializedName("mealType") var mealType: String? = null,
    @SerializedName("name") var name: String? = null,
    @SerializedName("summary") var summary: String? = null
)
