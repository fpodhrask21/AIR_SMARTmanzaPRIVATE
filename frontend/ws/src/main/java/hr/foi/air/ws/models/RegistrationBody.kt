package hr.foi.air.ws.models

data class RegistrationBody(
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String,
    val roleId: Int = 2
)