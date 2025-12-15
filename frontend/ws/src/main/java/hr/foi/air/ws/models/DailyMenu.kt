package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class DailyMenu(
    @SerializedName("dailyMenuId") val dailyMenuId: Int? = null,
    @SerializedName("menuId") val menuId: Int? = null,
    @SerializedName("date") val date: String? = null,
    @SerializedName("mealType") val mealType: String? = null,
    @SerializedName("meals") val meals: List<MealInMenu>? = null
)

