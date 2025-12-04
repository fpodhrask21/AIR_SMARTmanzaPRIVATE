package hr.foi.air.login.domain.model

data class User (
    val id: Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val role: String
)