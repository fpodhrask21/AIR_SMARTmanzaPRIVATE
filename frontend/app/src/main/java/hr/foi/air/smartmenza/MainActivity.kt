package hr.foi.air.smartmenza

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import hr.foi.air.login.LoginRoute
import hr.foi.air.login.MainScreen
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartMenzaTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Navigation.ROUTE_MAIN,
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Main screen
                    composable(Navigation.ROUTE_MAIN) {
                        MainScreen(
                            onLoginClicked = { navController.navigate(Navigation.ROUTE_LOGIN) },
                            onRegisterClicked = { navController.navigate(Navigation.ROUTE_REGISTER) }
                        )
                    }

                    // Login screen
                    composable(Navigation.ROUTE_LOGIN) {
                        LoginRoute(
                            onLoginSuccess = { navController.navigate(Navigation.ROUTE_HOME) },
                            onNavigateToRegister = { navController.navigate(Navigation.ROUTE_REGISTER) }
                        )
                    }

                    // Registration screen
                    composable(Navigation.ROUTE_REGISTER) {
                        // TODO: Create and call RegisterScreen(navController)
                    }

                    // Home screen
                    composable(Navigation.ROUTE_HOME) {
                        // TODO: Create and call HomeScreen(navController)
                    }
                }
            }
        }
    }
}
