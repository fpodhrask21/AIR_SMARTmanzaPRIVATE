package hr.foi.air.login.data.remote

import android.util.Log
import hr.foi.air.login.core.AuthError
import hr.foi.air.login.core.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException


suspend fun <T> safeApiCall(apiCall: suspend () -> T): NetworkResult<T> {
    return withContext(Dispatchers.IO) {
        try {
            val response = apiCall.invoke()
            NetworkResult.Success(response)
        } catch (throwable: Throwable) {
            val authError = when (throwable) {
                is HttpException -> parseHttpError(throwable)
                is IOException -> AuthError.NetworkError
                else -> AuthError.UnknownError
            }
            NetworkResult.Error(authError)
        }
    }
}

private fun parseHttpError(throwable: HttpException): AuthError {
    return try {
        val errorJsonString = throwable.response()?.errorBody()?.string()
        if (errorJsonString != null) {
            val jsonObject = JSONObject(errorJsonString)

            if (jsonObject.has("errors")) {
                val errorsArray = jsonObject.getJSONArray("errors")
                if (errorsArray.length() > 0) {
                    val backendMsg = errorsArray.getString(0).lowercase()

                    // BACKEND STRING U AUTHERROR
                    return when {
                        backendMsg.contains("invalid credentials") -> AuthError.InvalidCredentials
                        backendMsg.contains("email already exists") -> AuthError.EmailAlreadyExists
                        backendMsg.contains("weak password") -> AuthError.WeakPassword
                        else -> AuthError.UnknownError
                    }
                }
            }
        }
        AuthError.ServerError
    } catch (e: Exception) {
        AuthError.UnknownError
    }
}