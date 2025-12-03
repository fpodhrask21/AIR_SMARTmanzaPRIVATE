package hr.foi.air.smartmenza

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import hr.foi.air.login.LoginRoute
import hr.foi.air.login.MainScreen
import hr.foi.air.smartmenza.navigation.ReviewsPage
import hr.foi.air.smartmenza.navigation.ValidationTestPage
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartMenzaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Greeting je ostao, ali sam ga stavio u Box zajedno s NavHostom
                    // da se ne "gaze" međusobno ako želiš zadržati ovu strukturu privremeno.
                    // Najbolje je kasnije maknuti Greeting.
                    Box(modifier = Modifier.padding(innerPadding)) {
                        Greeting(
                            name = "Android",
                            modifier = Modifier
                        )

                        val navController = rememberNavController()

                        // PROMJENA: startDestination je sada "entry"
                        NavHost(navController, startDestination = "entry") {

                            // dodavanje stranica za navigaciju

                            // Ovdje je ubačen MainScreen (početni ekran)
                            composable("entry") {
                                MainScreen(
                                    onLoginClicked = { navController.navigate("login") },
                                    onRegisterClicked = { navController.navigate("register") }
                                )
                            }

                            composable("register") {
                                // RegisterScreen(navController) // TODO: implementirati kad budeš imao RegisterScreen
                                // Privremeno šaljem na reviews da vidiš da navigacija radi
                                Text(text = "Ovdje ide Registracija")
                            }

                            // Ovdje je ubačena Login logika
                            composable("login") {
                                LoginRoute(
                                    onLoginSuccess = { navController.navigate("home") },
                                    onNavigateToRegister = { navController.navigate("register") }
                                )
                            }

                            composable("home") {
                                // HomeScreen(navController)
                                Text(text = "Ovdje ide Home Screen")
                            }

                            composable("reviews") {
                                ReviewsPage()
                            }

                            // napravio za 7. vjezbu za AIR
                            composable("validacijaTest") {
                                ValidationTestPage()
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SmartMenzaTheme {
        Greeting("Android")
    }
}