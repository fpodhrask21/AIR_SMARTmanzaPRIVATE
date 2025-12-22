package hr.foi.air.smartmenza

import EntryPage
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import hr.foi.air.login.RegistrationPage
import hr.foi.air.login.presentation.LoginPage
import hr.foi.air.smartmenza.navigation.Screen

//ROOT navigation se odnosi na entry page, login i registration
@Composable
fun RootNavigation() {
    val rootNavController = rememberNavController()

    NavHost(
        navController = rootNavController,
        startDestination = Screen.Entry.route
    ) {

        composable(Screen.Entry.route) {
            EntryPage(
                onLoginClicked = {
                    rootNavController.navigate(Screen.Login.route)
                },
                onRegisterClicked = {
                    rootNavController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Login.route) {
            LoginPage(
                onLoginSuccess = {
                    rootNavController.navigate("main_app") {
                        popUpTo(Screen.Entry.route) { inclusive = true }
                    }
                },
                onNavigateBack = {
                    rootNavController.popBackStack()
                }
            )
        }

        composable(Screen.Register.route) {
            RegistrationPage(
                onNavigateBack = {
                    rootNavController.popBackStack()
                },
                onRegistrationSuccess = {
                    rootNavController.navigate("main_app") {
                        popUpTo(Screen.Entry.route) { inclusive = true }
                    }
                }
            )
        }

        composable("main_app") {
            MainAppNavigation()
        }
    }
}
