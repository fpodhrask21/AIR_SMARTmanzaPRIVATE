package hr.foi.air.login.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.login.core.AuthError
import hr.foi.air.login.core.NetworkResult
import hr.foi.air.login.data.AuthRepository
import hr.foi.air.login.data.LoginResult
import hr.foi.air.login.domain.use_case.ValidateEmailUseCase
import hr.foi.air.login.domain.use_case.ValidatePasswordUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repo: AuthRepository,
    private val validateEmail: ValidateEmailUseCase,
    private val validatePassword: ValidatePasswordUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()


    private val GOOGLE_CLIENT_ID = "292805306666-0msrptiq4so0rpd7814tms70941f140a.apps.googleusercontent.com"

    fun onEmailChange(newValue: String) = _state.update {
        it.copy(email = newValue, emailError = null, generalError = null)
    }
    fun onPasswordChange(newValue: String) = _state.update {
        it.copy(password = newValue, passwordError = null, generalError = null)
    }

    fun login() {
        val currentState = _state.value

        val emailResult = validateEmail(currentState.email)
        val passwordResult = validatePassword(currentState.password)

        if (!emailResult.successful || !passwordResult.successful) {
            _state.update {
                it.copy(
                    emailError = emailResult.errorMessage,
                    passwordError = passwordResult.errorMessage
                )
            }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, generalError = null) }
            val result = repo.login(currentState.email, currentState.password)
            handleResult(result)
        }
    }

    fun initiateGoogleLogin(context: Context) {
        _state.update { it.copy(isLoading = true, generalError = null) }

        viewModelScope.launch {
            val idToken = repo.getGoogleIdToken(context, GOOGLE_CLIENT_ID)

            if (idToken != null) {
                val result = repo.loginWithGoogleBackend("email_je_u_tokenu@google.com", idToken)
                handleResult(result)
            } else {
                _state.update { it.copy(isLoading = false, generalError = "Google prijava otkazana") }
            }
        }
    }

    private fun handleResult(result: NetworkResult<LoginResult>) {
        when (result) {
            is NetworkResult.Success -> {
                _state.update { it.copy(isLoading = false, isSuccess = true) }
            }
            is NetworkResult.Error -> {
                val errorMessage = when (result.error) {
                    AuthError.InvalidCredentials -> "Neispravna e-mail adresa ili lozinka."
                    AuthError.NetworkError -> result.error.toString()
                    AuthError.ServerError -> "Greška na serveru. Pokušajte kasnije."
                    else -> "Došlo je do nepoznate greške."
                }
                _state.update { it.copy(isLoading = false, generalError = errorMessage) }
            }
            is NetworkResult.Loading -> {
            }
        }
    }

    fun prefillCredentials(email: String, password: String) {
        _state.update {
            it.copy(
                email = email,
                password = password,
                emailError = null,
                passwordError = null,
                generalError = null
            )
        }
    }

}