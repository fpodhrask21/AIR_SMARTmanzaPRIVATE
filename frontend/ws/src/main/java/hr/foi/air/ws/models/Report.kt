package hr.foi.air.ws.models

import com.google.gson.annotations.SerializedName

data class Report (
    @SerializedName("id") var id: Int? = null,
    @SerializedName("reviewId") var reviewId: Int? = null,
    @SerializedName("reporterUserId") var reporterUserId: Int? = null,
    @SerializedName("reporterName") var reporterName: String? = null,
    @SerializedName("reason") var reason: String? = null,
    @SerializedName("createdAt") var createdAt: String? = null,
    @SerializedName("isResolved") var isResolved: Boolean? = null,
    @SerializedName("comment") var comment: String? = null
)