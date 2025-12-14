package hr.foi.air.smartmenza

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
import hr.foi.air.smartmenza.navigation.DailyMenuPage
import hr.foi.air.smartmenza.navigation.MenuCatalogPage
import hr.foi.air.smartmenza.navigation.ReviewsPage
import hr.foi.air.smartmenza.navigation.ValidationTestPage
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SmartMenzaTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "menuCatalog",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("entry") {
                            // EntryScreen(navController)
                        }

                        composable("register") {
                            // RegisterScreen(navController)
                        }

                        composable("login") {
                            // LoginScreen(navController)
                        }

                        composable("home") {
                            DailyMenuPage()
                        }

                        composable("menuCatalog") {
                            MenuCatalogPage(
                                onCreateMenuClick = { /* navController.navigate("menuCreate") */ },
                                onEditMenuClick = { menuId -> /* navController.navigate("menuEdit/$menuId") */ },
                                onDeleteMenuClick = { menuId -> /* delete + refresh */ }
                            )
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
}
