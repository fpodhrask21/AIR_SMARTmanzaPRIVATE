package hr.foi.air.ws.models

data class ReviewCreate (
    val userId: Int,
    val mealId: Int,
    val comment: String,
    val rating: Int
)