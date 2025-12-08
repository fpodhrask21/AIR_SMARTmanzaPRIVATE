package hr.foi.air.smartmenza.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Report
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Reviews : Screen("reviews", "Reviews", Icons.Default.RateReview)
    object Reports : Screen("reports", "Reports", Icons.Default.Report)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Reviews,
    Screen.Reports,
    Screen.Profile
)
