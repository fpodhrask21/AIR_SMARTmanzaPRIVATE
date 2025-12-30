package hr.foi.air.login.data.remote

data class LoginRequest(
    val email: String,
    val password: String,
    val provider: String = "Standard"
)
