package hr.foi.air.login.data

import hr.foi.air.login.data.remote.AuthApi
import hr.foi.air.login.data.remote.LoginRequest
import hr.foi.air.login.domain.model.User

class AuthRepository(
    private val api: AuthApi
) {
    suspend fun login(email: String, password: String): Result<LoginResult> {
        return try {
            val response = api.login(LoginRequest(email, password))

            if (response.success && response.user != null && response.token != null) {
                Result.success(
                    LoginResult(
                        token = response.token,
                        user = User(
                            id = response.user.id,
                            email = response.user.email,
                            firstName = response.user.firstName,
                            lastName = response.user.lastName,
                            role = response.user.role
                        )
                    )
                )
            } else {
                Result.failure(Exception(response.errors?.joinToString() ?: "Neuspješna prijava"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

data class LoginResult(
    val token: String,
    val user: User
)
