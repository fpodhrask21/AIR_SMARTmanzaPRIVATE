package hr.foi.air.smartmenza.ui.theme.components

import android.util.Log
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import hr.foi.air.smartmenza.navigation.bottomNavScreensAdmin
import hr.foi.air.smartmenza.navigation.bottomNavScreensUser

@Composable
fun BottomNavBar(
    navController: NavController,
    role: String
) {
    val currentRoute =
        navController.currentBackStackEntryAsState().value?.destination?.route

    val screens = when (role) {
        "Admin" -> bottomNavScreensAdmin
        "Employee" -> bottomNavScreensUser
        else -> bottomNavScreensUser
    }

    NavigationBar {
        screens.forEach { screen ->
            NavigationBarItem(
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        launchSingleTop = true
                        restoreState = true
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                    }
                },
                label = { Text(screen.title) },
                icon = { Icon(screen.icon, contentDescription = screen.title) }
            )
        }
    }
}

