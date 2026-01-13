package hr.foi.air.login.core

sealed class NetworkResult<out T> {
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error(val error: AuthError) : NetworkResult<Nothing>()
    object Loading : NetworkResult<Nothing>()
}