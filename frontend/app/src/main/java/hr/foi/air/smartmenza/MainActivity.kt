package hr.foi.air.smartmenza

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import dagger.hilt.android.AndroidEntryPoint
import hr.foi.air.smartmenza.ui.theme.SmartMenzaTheme
import hr.foi.air.smartmenza.viewmodels.MainViewModel
import hr.foi.air.smartmenza.worker.DailyMenuWorker
import java.util.concurrent.TimeUnit

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // Dozvola dana, sada možemo zakazati (ili samo pustiti da se zakazivanje odvije)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        checkAndRequestNotificationPermission()

        setContent {
            SmartMenzaTheme {
                val viewModel: MainViewModel = hiltViewModel()
                val state by viewModel.authState.collectAsState()

                AppEntry(authState = state)
                //RootNavigation() //Root navigation se odnosi na entry page, login i registration, zakomentirati ako zelite izbjeci login
                //MainAppNavigation()
            }
        }

        scheduleDailyMenuWorker()
    }

    private fun checkAndRequestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    private fun scheduleDailyMenuWorker() {
        // ZA testiranje:

        val testRequest = OneTimeWorkRequestBuilder<DailyMenuWorker>()
            .setInitialDelay(10, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(this).enqueue(testRequest)

        /*
        // KOD ZA PRODUKCIJU (jer ovaj ima delay):
        val now = java.util.Calendar.getInstance()
        val target = java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.HOUR_OF_DAY, 10)
            set(java.util.Calendar.MINUTE, 0)
            set(java.util.Calendar.SECOND, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        if (target.before(now)) {
            target.add(java.util.Calendar.DAY_OF_MONTH, 1)
        }
        val diff = target.timeInMillis - now.timeInMillis

        val dailyWork = androidx.work.PeriodicWorkRequestBuilder<DailyMenuWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(diff, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_menu_notification",
            androidx.work.ExistingPeriodicWorkPolicy.UPDATE,
            dailyWork
        )
        */
    }
}