package hr.foi.air.smartmenza.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.Star

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Entry : Screen("entry", "Entry", Icons.Default.Person)
    object Login : Screen("login", "Login", Icons.Default.Person)
    object Register : Screen("register", "Register", Icons.Default.Person)
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Recommendations : Screen("recommendations", "Preporuke", Icons.Default.Star)
    object Reviews : Screen("reviews", "Reviews", Icons.Default.RateReview)
    object Reports : Screen("reports", "Reports", Icons.Default.Report)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Statistics : Screen("statistics", "Statistics", Icons.Default.BarChart)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)
    object Favorite : Screen("favorites","Favorites",Icons.Default.Favorite)

}

//tu stavljamo sve stranice koje imaju bottom navigation bar
val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Recommendations,
    Screen.Reviews,
    Screen.Reports,
    Screen.Statistics,
    Screen.Profile,
    Screen.Profile,
    Screen.Favorite
)
