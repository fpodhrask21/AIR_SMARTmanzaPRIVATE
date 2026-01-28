package hr.foi.air.ws.models

data class UserDataDto(
    val userId: Int,
    val height: Double,
    val weight: Double,
    val age: Int,
    val weightGoal: Double,
    val sex: String,
    val activityLevel: Int
)

data class UserDataUpsertBody(
    val height: Double,
    val weight: Double,
    val age: Int,
    val weightGoal: Double,
    val sex: String,
    val activityLevel: Int
)
