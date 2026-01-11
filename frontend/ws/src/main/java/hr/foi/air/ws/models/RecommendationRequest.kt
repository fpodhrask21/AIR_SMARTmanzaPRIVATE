package hr.foi.air.ws.models

data class RecommendationRequest(
    val userId: Int,
    val goalCalories: Int,
    val goalProtein: Int,
    val goalFat: Int
)
