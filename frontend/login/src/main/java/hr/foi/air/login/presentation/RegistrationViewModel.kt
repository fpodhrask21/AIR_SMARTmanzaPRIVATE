package hr.foi.air.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.login.core.AuthError
import hr.foi.air.login.core.NetworkResult
import hr.foi.air.login.data.AuthRepository
import hr.foi.air.login.data.remote.RegisterRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RegistrationState(
    val firstName: String = "",
    val firstNameError: String? = null,
    val lastName: String = "",
    val lastNameError: String? = null,
    val email: String = "",
    val emailError: String? = null,
    val password: String = "",
    val passwordError: String? = null,
    val confirmPassword: String = "",
    val confirmPasswordError: String? = null,
    val role: String = "Student",
    val isLoading: Boolean = false,
    val generalError: String? = null
)
@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val repo: AuthRepository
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

        val s = _state.value

        var isValid = true

        if (s.firstName.isBlank()) {
            _state.update { it.copy(firstNameError = "Ime je obavezno") }
            isValid = false
        }
        if (s.lastName.isBlank()) {
            _state.update { it.copy(lastNameError = "Prezime je obavezno") }
            isValid = false
        }
        if (s.email.isBlank()) {
            _state.update { it.copy(emailError = "E-mail je obavezan") }
            isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(s.email).matches()) {
            _state.update { it.copy(emailError = "Neispravan format e-maila") }
            isValid = false
        }
        if (s.password.length < 6) {
            _state.update { it.copy(passwordError = "Lozinka mora imati barem 6 znakova") }
            isValid = false
        }
        if (s.password != s.confirmPassword) {
            _state.update { it.copy(confirmPasswordError = "Lozinke se ne podudaraju") }
            isValid = false
        }

        if (!isValid) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, generalError = null) }

            val request = RegisterRequest(
                firstName = s.firstName,
                lastName = s.lastName,
                email = s.email,
                password = s.password
                // role se zasad ne šalje u requestu
            )

            val result = repo.register(request)

            when (result) {
                is NetworkResult.Success -> {
                    _state.update { it.copy(isLoading = false) }
                }
                is NetworkResult.Error -> {
                    // MAPIRANJE GREŠAKA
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