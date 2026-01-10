package hr.foi.air.login.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.login.core.AuthError
import hr.foi.air.login.core.NetworkResult
import hr.foi.air.login.data.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state
    private val GOOGLE_CLIENT_ID = "292805306666-0msrptiq4so0rpd7814tms70941f140a.apps.googleusercontent.com"

    fun onEmailChange(newValue: String){
        _state.update { it.copy(email = newValue, emailError = null, generalError = null) }
    }
    fun onPasswordChange(newValue: String) {
        _state.update { it.copy(password = newValue, passwordError = null, generalError = null) }
    }

    fun login() {
        val currentState = _state.value

        val emailValid = validateEmail(currentState.email)
        val passwordValid = validatePassword(currentState.password)

        if (!emailValid || !passwordValid) return

        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, generalError = null)
            val result = repo.login(currentState.email, currentState.password)

            when (result) {
                is NetworkResult.Success -> {
                    _state.value = _state.value.copy(isLoading = false, isSuccess = true)
                }
                is NetworkResult.Error -> {
                    val errorMessage = when (result.error) {
                        AuthError.InvalidCredentials -> "Neispravna e-mail adresa ili lozinka."
                        AuthError.NetworkError -> "Provjerite internetsku vezu."
                        AuthError.ServerError -> "Greška na serveru. Pokušajte kasnije."
                        else -> "Došlo je do nepoznate greške."
                    }
                    _state.update { it.copy(isLoading = false, generalError = errorMessage) }
                }
                is NetworkResult.Loading -> {}
            }
        }
    }

    fun initiateGoogleLogin(context: Context) {
        _state.update { it.copy(isLoading = true, generalError = null) }

        viewModelScope.launch {
            val idToken = repo.getGoogleIdToken(context, GOOGLE_CLIENT_ID)

            if (idToken != null) {

                val result = repo.loginWithGoogleBackend("email_je_u_tokenu@google.com", idToken)

                if (result.isSuccess) {
                    _state.update { it.copy(isLoading = false, isSuccess = true) }
                } else {
                    val errorMsg = result.exceptionOrNull()?.message ?: "Greška na serveru"
                    _state.update { it.copy(isLoading = false, generalError = errorMsg) }
                }
            } else {
                _state.update { it.copy(isLoading = false, generalError = "Google prijava otkazana") }
            }
        }
    }

    private fun validateEmail(email: String): Boolean {
        if (email.isBlank()) {
            _state.update { it.copy(emailError = "E-mail je obavezan") }
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _state.update { it.copy(emailError = "Neispravan format e-maila") }
            return false
        }
        return true
    }

    private fun validatePassword(password: String): Boolean {
        if (password.isBlank()) {
            _state.update { it.copy(passwordError = "Lozinka je obavezna") }
            return false
        }
        if (password.length < 6) {
            _state.update { it.copy(passwordError = "Lozinka mora imati barem 6 znaka") }
            return false
        }
        return true
    }

}

data class LoginState(
    val email: String = "",
    val emailError: String? = null,
    val password: String = "",
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val generalError: String? = null,
    val isSuccess: Boolean = false
)

