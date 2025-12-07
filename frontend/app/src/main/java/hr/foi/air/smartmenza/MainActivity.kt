package hr.foi.air.smartmenza

import EntryPage
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import hr.foi.air.login.RegistrationPage
import hr.foi.air.login.presentation.LoginPage
import hr.foi.air.smartmenza.navigation.ReviewsPage
import hr.foi.air.smartmenza.navigation.ValidationTestPage
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartMenzaTheme {
                val navController = rememberNavController()
                NavHost(navController, startDestination = "entry") {
                    composable("entry") {
                        EntryPage(
                            onLoginClicked = { navController.navigate("login") },
                            onRegisterClicked = { navController.navigate("register") }
                        )
                    }

                    composable("register") {
                        RegistrationPage(
                            onNavigateBack = { navController.popBackStack() },
                            onRegistrationSuccess = { /*Reg logika*/ }
                        )
                    }

                    composable("login") {
                        LoginPage()
                    }

                    composable("home") {
                        Text(text = "Ovdje ide Home Screen")
                    }

                    composable("reviews") {
                        ReviewsPage()
                    }

                    composable("validacijaTest") {
                        ValidationTestPage()
                    }
                }
            }
        }
    }
}
