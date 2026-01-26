package hr.foi.air.smartmenza

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import hr.foi.air.smartmenza.viewmodels.AuthState

@Composable
fun AppEntry(authState: AuthState) {
    when (authState) {
        is AuthState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                // TODO: Staviti image neki
                CircularProgressIndicator()
            }
        }
        is AuthState.Authenticated -> {
            val role = (authState).role

            when(role) {
                "Admin" -> AdminAppNavigation(role)
                "Employee" -> UserAppNavigation(role)
                "Student" -> UserAppNavigation(role)
            }
        }
        is AuthState.Unauthenticated -> RootNavigation()
    }
}