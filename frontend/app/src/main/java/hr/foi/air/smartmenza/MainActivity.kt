package hr.foi.air.smartmenza

import EntryPage
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import hr.foi.air.login.RegistrationPage
import hr.foi.air.login.presentation.LoginPage
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SmartMenzaTheme {
                val rootNavController = rememberNavController()

                NavHost(navController = rootNavController, startDestination = "entry") {
                    
                    composable("entry") {
                        EntryPage(
                            onLoginClicked = { rootNavController.navigate("login") },
                            onRegisterClicked = { rootNavController.navigate("register") }
                        )
                    }

                    composable("register") {
                        RegistrationPage(
                            onNavigateBack = { rootNavController.popBackStack() },
                            onRegistrationSuccess = {
                                rootNavController.navigate("main_app") {
                                    popUpTo("entry") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("login") {
                        LoginPage(
                           onLoginSuccess = { 
                               rootNavController.navigate("main_app") {
                                   popUpTo("entry") { inclusive = true }
                               }
                           },
                           onNavigateBack = { rootNavController.popBackStack() }
                        )
                    }
                        composable("main_app") {
                        MainAppNavigation() 
                    }
                }
            }
        }
    }
}