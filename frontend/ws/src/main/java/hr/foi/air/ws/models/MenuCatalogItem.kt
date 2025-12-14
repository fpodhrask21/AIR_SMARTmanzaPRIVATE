package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class MenuCatalogItem(
    @SerializedName("menuId") val menuId: Int? = null,
    @SerializedName("summary") val summary: String? = null
)
