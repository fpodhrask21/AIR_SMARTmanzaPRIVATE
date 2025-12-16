package hr.foi.air.smartmenza

import EntryPage
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import hr.foi.air.login.RegistrationPage
import hr.foi.air.login.presentation.LoginPage
import hr.foi.air.smartmenza.navigation.DailyMenuPage
import hr.foi.air.smartmenza.navigation.MenuCatalogPage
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
                val rootNavController = rememberNavController()

                NavHost(
                    navController = rootNavController,
                    startDestination = "entry"
                ) {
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

@Composable
fun MainAppNavigation() {
    val navController = rememberNavController()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "menuCatalog",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { DailyMenuPage() }

            composable("menuCatalog") {
                MenuCatalogPage(
                    onCreateMenuClick = { /* navController.navigate("menuCreate") */ },
                    onEditMenuClick = { menuId -> /* navController.navigate("menuEdit/$menuId") */ },
                    onDeleteMenuClick = { menuId -> /* delete + refresh */ }
                )
            }

            composable("reviews") { ReviewsPage() }

            composable("validacijaTest") { ValidationTestPage() }
        }
    }
}
