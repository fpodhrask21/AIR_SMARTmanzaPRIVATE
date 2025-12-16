package hr.foi.air.smartmenza

import EntryPage
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import hr.foi.air.smartmenza.navigation.DailyMenuPage
import hr.foi.air.smartmenza.navigation.ProfilePage
import hr.foi.air.smartmenza.navigation.ReportsPage
import hr.foi.air.smartmenza.navigation.ReviewsPage
import hr.foi.air.smartmenza.navigation.Screen
import hr.foi.air.smartmenza.ui.theme.components.BottomNavBar

@Composable
fun MainAppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController)
        }
    ) {
        padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) { DailyMenuPage() }
            composable(Screen.Reviews.route) { ReviewsPage() }
            composable(Screen.Reports.route) { ReportsPage() }
            composable(Screen.Profile.route) { ProfilePage() }
        }
        }
    }