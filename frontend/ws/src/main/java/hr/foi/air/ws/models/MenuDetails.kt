package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class MenuDetails(
    @SerializedName("id") var id: Int? = null,
    @SerializedName("date") var date: String? = null,
    @SerializedName("mealType") var mealType: String? = null,
    @SerializedName("name") var name: String? = null,
    @SerializedName("meals") var meals: List<MealInMenu>? = null
)
