package hr.foi.air.smartmenza.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.Star

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Entry : Screen("entry", "Entry", Icons.Default.Person)
    object Login : Screen("login", "Prijava", Icons.Default.Person)
    object Register : Screen("register", "Registriraj", Icons.Default.Person)
    object Home : Screen("home", "Početna", Icons.Default.Home)
    object Recommendations : Screen("recommendations", "Preporuke", Icons.Default.Star)
    object Profile : Screen("profile", "Profil", Icons.Default.Person)
    object Statistics : Screen("statistics", "Statistika", Icons.Default.BarChart)
    object Settings : Screen("settings", "Postavke", Icons.Default.Settings)
    object Favorite : Screen("favorites","Favoriti",Icons.Default.Favorite)
    object ProfileEdit : Screen("profile_edit", "Uredi profil", Icons.Default.Person)

}

//tu stavljamo sve stranice su na bottom navigation bar
val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Recommendations,
    Screen.Favorite,
    Screen.Statistics,
    Screen.Profile
)
