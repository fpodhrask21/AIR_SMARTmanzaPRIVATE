package hr.foi.air.login.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.login.data.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val state: StateFlow<LoginUiState> = _state

    private val GOOGLE_CLIENT_ID = "292805306666-0msrptiq4so0rpd7814tms70941f140a.apps.googleusercontent.com"

    fun login(email: String, password: String) {
        _state.value = LoginUiState.Loading

        viewModelScope.launch {
            val result = repo.login(email, password)
            if (result.isSuccess) {
                _state.value = LoginUiState.Success(result.getOrThrow())
            } else {
                _state.value = LoginUiState.Error(result.exceptionOrNull()?.message ?: "Greška")
            }
        }
    }

    fun initiateGoogleLogin(context: Context) {
        _state.value = LoginUiState.Loading

        viewModelScope.launch {
            val idToken = repo.getGoogleIdToken(context, GOOGLE_CLIENT_ID)

            if (idToken != null) {

                val result = repo.loginWithGoogleBackend("email_je_u_tokenu@google.com", idToken)

                if (result.isSuccess) {
                    _state.value = LoginUiState.Success(result.getOrThrow())
                } else {
                    _state.value = LoginUiState.Error(result.exceptionOrNull()?.message ?: "Greška na serveru")
                }
            } else {
                _state.value = LoginUiState.Error("Google prijava otkazana")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repo.logout()
            _state.value = LoginUiState.Idle
        }
    }
}

sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Error(val message: String) : LoginUiState()
    data class Success(val data: Any) : LoginUiState()
}
