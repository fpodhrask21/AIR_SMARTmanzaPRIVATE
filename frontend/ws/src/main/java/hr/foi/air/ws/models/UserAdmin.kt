package hr.foi.air.ws.models

data class UserAdmin(
    val id: Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val role: String
)
