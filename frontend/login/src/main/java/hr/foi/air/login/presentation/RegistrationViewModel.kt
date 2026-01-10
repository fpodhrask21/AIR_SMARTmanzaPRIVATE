package hr.foi.air.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.login.core.AuthError
import hr.foi.air.login.core.NetworkResult
import hr.foi.air.login.data.AuthRepository
import hr.foi.air.login.data.remote.RegisterRequest
import hr.foi.air.login.domain.use_case.ValidateEmailUseCase
import hr.foi.air.login.domain.use_case.ValidatePasswordUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val repo: AuthRepository,
    private val validateEmail: ValidateEmailUseCase,
    private val validatePassword: ValidatePasswordUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(RegistrationState())
    val state: StateFlow<RegistrationState> = _state.asStateFlow()

    fun onFirstNameChange(v: String) = _state.update { it.copy(firstName = v, firstNameError = null, generalError = null) }
    fun onLastNameChange(v: String) = _state.update { it.copy(lastName = v, lastNameError = null, generalError = null) }
    fun onEmailChange(v: String) = _state.update { it.copy(email = v, emailError = null, generalError = null) }
    fun onPasswordChange(v: String) = _state.update { it.copy(password = v, passwordError = null, generalError = null) }
    fun onConfirmPasswordChange(v: String) = _state.update { it.copy(confirmPassword = v, confirmPasswordError = null, generalError = null) }
    fun onRoleChange(v: String) = _state.update { it.copy(role = v) }

    fun register() {

        val currentState = _state.value

        val emailResult = validateEmail(currentState.email)
        val passwordResult = validatePassword(currentState.password)

        val isFirstNameValid = currentState.firstName.isNotBlank()
        val isLastNameValid = currentState.lastName.isNotBlank()
        val isConfirmPassValid = currentState.password == currentState.confirmPassword

        if (!emailResult.successful) _state.update { it.copy(emailError = emailResult.errorMessage) }
        if (!passwordResult.successful) _state.update { it.copy(passwordError = passwordResult.errorMessage) }
        if (!isFirstNameValid) _state.update { it.copy(firstNameError = "Ime je obavezno") }
        if (!isLastNameValid) _state.update { it.copy(lastNameError = "Prezime je obavezno") }
        if (!isConfirmPassValid) _state.update { it.copy(confirmPasswordError = "Lozinke se ne podudaraju") }

        if (!emailResult.successful || !passwordResult.successful || !isFirstNameValid || !isLastNameValid || !isConfirmPassValid) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, generalError = null) }

            val request = RegisterRequest(
                firstName = currentState.firstName,
                lastName = currentState.lastName,
                email = currentState.email,
                password = currentState.password
                // role se zasad ne šalje u requestu
            )

            val result = repo.register(request)

            when (result) {
                is NetworkResult.Success -> _state.update { it.copy(isLoading = false) }
                is NetworkResult.Error -> {
                    val errorMsg = when (result.error) {
                        AuthError.EmailAlreadyExists -> "Ova e-mail adresa je već registrirana."
                        AuthError.WeakPassword -> "Lozinka je preslaba. Koristite slova i brojeve."
                        AuthError.NetworkError -> "Provjerite internetsku vezu."
                        AuthError.ServerError -> "Greška na serveru. Pokušajte kasnije."
                        else -> "Registracija nije uspjela. Pokušajte ponovno."
                    }
                    _state.update { it.copy(isLoading = false, generalError = errorMsg) }
                }
                is NetworkResult.Loading -> {}
            }
        }
    }
}