package hr.foi.air.smartmenza
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import hr.foi.air.smartmenza.navigation.DailyMenuPage
import hr.foi.air.smartmenza.navigation.ProfilePage
import hr.foi.air.smartmenza.navigation.Screen
import hr.foi.air.smartmenza.navigation.SettingsPage
import hr.foi.air.smartmenza.navigation.StatisticsPageUser
import hr.foi.air.smartmenza.ui.theme.components.BottomNavBar
import hr.foi.air.smartmenza.navigation.MealPage
import androidx.navigation.NavType
import androidx.navigation.navArgument
import hr.foi.air.smartmenza.navigation.FavoritesPage
import hr.foi.air.smartmenza.navigation.ProfileEditPage
import hr.foi.air.smartmenza.navigation.RecommendationsPage
import hr.foi.air.smartmenza.navigation.UserDataPage


@Composable
fun UserAppNavigation(role: String) {
    val navController = rememberNavController()
    val ROUTE_MEAL = "meal/{mealId}"
    fun mealRoute(mealId: Int) = "meal/$mealId"

    Scaffold(
        bottomBar = {
            BottomNavBar(navController, role)
        }
    ) {
        padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) {
                /*CatalogPage(
                    onCreateMenuClick = {
                        // TODO: navigate to CreateMenuPage
                    },
                    onEditMenuClick = { menuId ->
                        // TODO: navigate to EditMenuPage(menuId)
                    },

                    onMealClick = { mealId ->
                        navController.navigate("meal/$mealId")
                    },
                    onCreateMealClick = {
                        // TODO: navigate to CreateMealPage
                    },
                    onEditMealClick = { mealId ->
                        // TODO: navigate to EditMealPage(mealId)
                    }
                )*/

                DailyMenuPage(
                    onMealClick = { mealId ->
                        navController.navigate(mealRoute(mealId))
                    }
                )
            }

            composable(Screen.ProfileEdit.route) {
                ProfileEditPage(
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Recommendations.route) { RecommendationsPage() }

            composable(Screen.Profile.route) { ProfilePage(navController = navController) }
            
            composable(
                route = ROUTE_MEAL,
                arguments = listOf(navArgument("mealId") { type = NavType.IntType })
            ) { backStackEntry ->
                val mealId = backStackEntry.arguments?.getInt("mealId") ?: return@composable
                MealPage(
                    mealId = mealId,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Statistics.route) { StatisticsPageUser() }

            composable ( Screen.Settings.route) {
                SettingsPage(
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Favorite.route) {
                FavoritesPage(
                    userId = 3, // Privremeno hardkodiran ID za testiranje
                    onBack = { navController.popBackStack() },
                    onMealClick = { mealId ->
                        navController.navigate("meal/$mealId")
                    }
                )
            }

            composable(Screen.UserData.route) {
                UserDataPage(
                    userId = 3, // za sad hardcode dok ne spojiš pravi userId
                    onBack = { navController.popBackStack() }
                )
            }

        }
    }
}