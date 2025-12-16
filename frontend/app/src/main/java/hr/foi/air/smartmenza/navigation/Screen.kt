package hr.foi.air.smartmenza.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Report
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Entry : Screen("entry", "Entry", Icons.Default.Person)
    object Login : Screen("login", "Login", Icons.Default.Person)
    object Register : Screen("register", "Register", Icons.Default.Person)

    object Home : Screen("home", "Home", Icons.Default.Home)
    object Reviews : Screen("reviews", "Reviews", Icons.Default.RateReview)
    object Reports : Screen("reports", "Reports", Icons.Default.Report)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)

}
//tu stavljamo sve stranice koje imaju bottom navigation bar
val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Reviews,
    Screen.Reports,
    Screen.Profile
)
