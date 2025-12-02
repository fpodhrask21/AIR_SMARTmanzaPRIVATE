package hr.foi.air.smartmenza

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import hr.foi.air.smartmenza.navigation.ReviewsPage
import hr.foi.air.smartmenza.navigation.ValidationTestPage
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme
import hr.foi.air.smartmenza.navigation.DailyMenuPage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartMenzaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                val navController = rememberNavController()
                    NavHost(navController, startDestination = "home") {
                        //dodavanje stranica za navigaciju
                        composable("entry") {
                            //EntryScreen(navController) //napraviti entryscreen
                        }

                        composable("register") {
                            //RegisterScreen(navController) //napraviti register screen
                        }

                        composable("login") {
                            //LoginScreen(navController) //napraviti login screen
                        }

                        composable("home") {
                            DailyMenuPage()
                        }
                        composable("reviews") {
                            ReviewsPage()
                        }
                        //napravio za 7. vjezbu za AIR
                        composable("validacijaTest") {
                            ValidationTestPage()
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