package hr.foi.air.smartmenza

import androidx.compose.runtime.Composable

@Composable
fun AppEntry(isLoggedIn: Boolean) {
    if (!isLoggedIn) {
        RootNavigation()
    } else {
        MainAppNavigation()
    }
}