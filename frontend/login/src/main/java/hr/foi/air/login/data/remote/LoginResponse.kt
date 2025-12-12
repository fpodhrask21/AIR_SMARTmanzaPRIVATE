package hr.foi.air.login.data.remote

data class LoginResponse(
    val success: Boolean,
    val token: String?,
    val refreshToken: String? = null, // ne vraca zasada
    val user: UserResponse?,
    val errors: List<String>?
)

data class UserResponse(
    val id: Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val role: String
)
