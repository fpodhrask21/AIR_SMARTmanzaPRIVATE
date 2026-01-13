package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import hr.foi.air.smartmenza.ui.theme.components.SettingsSwitchRow
import hr.foi.air.smartmenza.viewmodels.SettingsViewModel

@Composable
fun SettingsPage(onBack: () -> Unit) {

    val context = LocalContext.current
    val viewModel = remember {
        SettingsViewModel(context)
    }

    val darkMode by viewModel.darkModeEnabled.collectAsState()
    val dailyMenu by viewModel.dailyMenuEnabled.collectAsState()
    val recommendedMeals by viewModel.recommendedMealsEnabled.collectAsState()
    val canteenNotifications by viewModel.canteenNotificationsEnabled.collectAsState()
    val specialOffers by viewModel.specialOffersEnabled.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )
            }

            Text(
                text = "Postavke",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Spacer(Modifier.height(24.dp))

        Text("Obavijesti")

        SettingsSwitchRow(
            title = "Dnevni meni",
            checked = dailyMenu,
            onCheckedChange = { viewModel.setDailyMenu(context, it) }
        )

        SettingsSwitchRow(
            title = "Preporučena jela",
            checked = recommendedMeals,
            onCheckedChange = { viewModel.setRecommendedMeals(context, it) }
        )

        SettingsSwitchRow(
            title = "Obavijesti menze",
            checked = canteenNotifications,
            onCheckedChange = { viewModel.setCanteenNotifications(context,it) }
        )

        SettingsSwitchRow(
            title = "Posebne ponude",
            checked = specialOffers,
            onCheckedChange = { viewModel.setSpecialOffers(context,it) }
        )

        Spacer(Modifier.height(24.dp))
        Text("Ostalo")

        SettingsSwitchRow(
            title = "Tamni nacin rada",
            checked = darkMode,
            onCheckedChange = { viewModel.setDarkMode(context,it) }
        )
    }
}
