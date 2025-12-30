package hr.foi.air.login.data

import hr.foi.air.login.data.remote.AuthApi
import hr.foi.air.login.data.remote.LoginRequest
import hr.foi.air.login.data.remote.RegisterRequest
import hr.foi.air.login.data.storage.UserPreferencesRepository
import hr.foi.air.login.domain.model.User
import javax.inject.Inject
import javax.inject.Singleton
import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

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

    suspend fun getGoogleIdToken(context: Context, serverClientId: String): String? {
        return try {
            val credentialManager = CredentialManager.create(context)

            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(serverClientId)
                .setAutoSelectEnabled(true)
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val result = credentialManager.getCredential(
                request = request,
                context = context
            )

            val credential = result.credential
            if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                return googleIdTokenCredential.idToken // VRAĆAMO SAMO TOKEN
            }
            null
        } catch (e: GetCredentialException) {
            Log.e("AuthRepository", "Google popup error: ${e.message}")
            null
        } catch (e: Exception) {
            Log.e("AuthRepository", "Unknown error: ${e.message}")
            null
        }
    }

    suspend fun loginWithGoogleBackend(email: String, googleToken: String): Result<LoginResult> {
        return try {
            val request = LoginRequest(
                email = email,
                password = googleToken,
                provider = "Google"
            )
            val response = api.login(request)

            if (response.success && response.user != null && response.token != null) {
                prefs.saveAccessToken(response.token)
                response.refreshToken?.let { prefs.saveRefreshToken(it) }
                prefs.saveUser(response.user.id, response.user.role)

                Result.success(LoginResult(response.token, User(response.user.id, response.user.email, response.user.firstName, response.user.lastName, response.user.role)))
            } else {
                Result.failure(Exception(response.errors?.joinToString() ?: "Neuspjeh"))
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
