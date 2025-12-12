package hr.foi.air.login.data

import hr.foi.air.login.data.remote.AuthApi
import hr.foi.air.login.data.remote.LoginRequest
import hr.foi.air.login.data.remote.RegisterRequest
import hr.foi.air.login.data.storage.UserPreferencesRepository
import hr.foi.air.login.domain.model.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val api: AuthApi,
    private val prefs: UserPreferencesRepository
) {

    suspend fun login(email: String, password: String): Result<LoginResult> {
        return try {
            val response = api.login(LoginRequest(email, password))

            if (response.success && response.user != null && response.token != null) {

                prefs.saveAccessToken(response.token)
                response.refreshToken?.let { prefs.saveRefreshToken(it) }
                prefs.saveUser(response.user.id, response.user.role)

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

    suspend fun register(request: RegisterRequest): Result<LoginResult> {
        return try {
            val response = api.register(request)

            if (response.success && response.user != null && response.token != null) {
                prefs.saveAccessToken(response.token)
                response.refreshToken?.let { prefs.saveRefreshToken(it) }
                prefs.saveUser(response.user.id, response.user.role)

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
                Result.failure(Exception(response.errors?.joinToString() ?: "Registracija neuspješna"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun logout() {
        prefs.clear()
    }
}
