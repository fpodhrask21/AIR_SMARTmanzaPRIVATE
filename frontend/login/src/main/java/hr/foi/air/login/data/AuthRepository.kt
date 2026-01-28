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
import hr.foi.air.login.core.NetworkResult
import hr.foi.air.login.data.mapper.toUser
import hr.foi.air.login.data.remote.safeApiCall
import kotlinx.coroutines.flow.Flow


@Singleton
class AuthRepository @Inject constructor(
    private val api: AuthApi,
    private val prefs: UserPreferencesRepository
) {

    val currentUser: Flow<User?> = prefs.userFlow

    suspend fun login(email: String, password: String): NetworkResult<LoginResult> {
        return safeApiCall {
            val request = LoginRequest(email, password)
            val response = api.login(request)
            handleAuthResponse(response)
            }
        }

    suspend fun loginWithGoogleBackend(email: String, googleToken: String): NetworkResult<LoginResult> {
        return safeApiCall {
            val request = LoginRequest(email = email, password = googleToken, provider = "Google")
            val response = api.login(request)
            handleAuthResponse(response)
        }
    }

    suspend fun register(request: RegisterRequest): NetworkResult<LoginResult> {
    return safeApiCall {
        val response = api.register(request)
        handleAuthResponse(response)
        }
    }


    suspend fun getGoogleIdToken(context: Context, serverClientId: String): String? {
        return try {
            val credentialManager = CredentialManager.create(context)
            Log.d("tag","sdasd")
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
    suspend fun logout() {
        prefs.clearSession()
    }
    private suspend fun handleAuthResponse(response: hr.foi.air.login.data.remote.LoginResponse): LoginResult {
        if (response.success && response.token != null) {
            val domainUser = response.toUser()
            prefs.saveSession(domainUser, response.token, response.refreshToken)
            return LoginResult(response.token, domainUser)
        } else {
            throw Exception(response.errors?.joinToString() ?: "Autentifikacija neuspješna")
        }
    }
}