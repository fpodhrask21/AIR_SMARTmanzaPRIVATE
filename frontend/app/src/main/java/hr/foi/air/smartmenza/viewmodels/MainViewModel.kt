package hr.foi.air.smartmenza.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.login.data.AuthRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    authRepository: AuthRepository
) : ViewModel() {

    val authState: StateFlow<AuthState> = authRepository.currentUser
        .map { user ->
            when {
                user == null -> AuthState.Unauthenticated
                else -> AuthState.Authenticated(user.role)
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            AuthState.Loading
        )
}

sealed interface AuthState {
    object Loading : AuthState
    data class Authenticated(val role: String) : AuthState
    object Unauthenticated : AuthState
}