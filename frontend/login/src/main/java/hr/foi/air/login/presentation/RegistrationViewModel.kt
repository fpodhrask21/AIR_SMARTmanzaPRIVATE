package hr.foi.air.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.login.data.AuthRepository
import hr.foi.air.login.data.remote.RegisterRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val state: StateFlow<LoginUiState> = _state

    fun register(firstName: String, lastName: String, email: String, pass: String, confirmPass: String) {

        if (firstName.isBlank() || lastName.isBlank() || email.isBlank() || pass.isBlank()) {
            _state.value = LoginUiState.Error("Molimo ispunite sva polja")
            return
        }

        if (pass != confirmPass) {
            _state.value = LoginUiState.Error("Lozinke se ne podudaraju")
            return
        }

        _state.value = LoginUiState.Loading

        viewModelScope.launch {
            val request = RegisterRequest(
                firstName = firstName,
                lastName = lastName,
                email = email,
                password = pass
            )

            val result = repo.register(request)

            if (result.isSuccess) {
                _state.value = LoginUiState.Success(result.getOrThrow())
            } else {
                _state.value = LoginUiState.Error(result.exceptionOrNull()?.message ?: "Greška pri registraciji")
            }
        }
    }
}