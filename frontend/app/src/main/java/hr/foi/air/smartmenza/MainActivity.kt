package hr.foi.air.smartmenza

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme
import hr.foi.air.smartmenza.viewmodels.MainViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SmartMenzaTheme {
                val viewModel: MainViewModel = hiltViewModel()
                val isLoggedIn = viewModel.isUserLoggedIn.collectAsState().value

                AppEntry(isLoggedIn = isLoggedIn)
            }
        }
    }
}