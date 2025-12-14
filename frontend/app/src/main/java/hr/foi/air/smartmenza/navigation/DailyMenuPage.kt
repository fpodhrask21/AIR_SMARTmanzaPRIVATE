package hr.foi.air.smartmenza.navigation

import android.R
import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.DailyMenuViewModel
import hr.foi.air.smartmenza.ui.theme.components.MenuCard
import hr.foi.air.smartmenza.ui.theme.components.MealCard
import hr.foi.air.ws.models.DailyMenu
import hr.foi.air.ws.models.MenuDetails
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

private fun LocalDate.toApiString(): String = this.toString() // "yyyy-MM-dd"

@Composable
fun DailyMenuPage(
    viewModel: DailyMenuViewModel = viewModel()
) {
    // LiveData -> State
    val menus by viewModel.dailyMenus.observeAsState(emptyList())
    val isLoading by viewModel.isLoading.observeAsState(false)
    val errorMessage by viewModel.errorMessage.observeAsState(null)
    val selectedDetails by viewModel.selectedMenuDetails.observeAsState()

    var selectedDate by rememberSaveable { mutableStateOf(LocalDate.now()) }
    var selectedMealType by rememberSaveable { mutableStateOf("Ručak") }

    // Svaka promjena datuma ili obroka -> novi poziv prema backendu
    LaunchedEffect(selectedDate, selectedMealType) {
        viewModel.loadDailyMenus(selectedDate.toApiString(), selectedMealType)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Title()

        Spacer(Modifier.height(16.dp))

        DateSelector(
            selectedDate = selectedDate,
            onDateChange = { selectedDate = it }
        )

        Spacer(Modifier.height(16.dp))

        MealTypeTabs(
            selectedMealType = selectedMealType,
            onMealTypeSelected = { selectedMealType = it }
        )

        Spacer(Modifier.height(16.dp))

        val error = errorMessage

        when {
            isLoading == true -> LoadingIndicator()

            error != null -> ErrorBox(
                message = error,
                onRetry = {
                    viewModel.loadDailyMenus(selectedDate.toApiString(), selectedMealType)
                }
            )

            menus.isEmpty() -> EmptyState("Trenutno nema dostupnog menija.")

            else -> DailyMenuList(
                menus = menus,
                selectedDetails = selectedDetails,
                onMenuClick = { menu ->
                    val id = menu.menuId ?: return@DailyMenuList
                    if (selectedDetails?.id == id) {
                        // već otvoren -> zatvori
                        viewModel.clearSelectedMenu()
                    } else {
                        // učitaj detalje za kliknuti meni
                        viewModel.loadMenuDetails(id)
                    }
                }
            )
        }
    }
}

/* ------------------------- Navigacija po datumima ------------------------- */
@Composable
private fun Title() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = androidx.compose.ui.graphics.Color.LightGray, shape = RectangleShape),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            "Jelovnik",
            style = MaterialTheme.typography.headlineLarge)
    }
}


@Composable
private fun DateSelector(
    selectedDate: LocalDate,
    onDateChange: (LocalDate) -> Unit
) {
    val today = LocalDate.now()
    val tomorrow = today.plusDays(1)
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.")

    val label = when (selectedDate) {
        today -> "Danas"
        tomorrow -> "Sutra"
        else -> {
            val dayName = selectedDate.dayOfWeek.getDisplayName(
                TextStyle.FULL,
                Locale.getDefault()
            )
            "$dayName\n${selectedDate.format(formatter)}"
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "<",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.clickable {
                onDateChange(selectedDate.minusDays(1))
            }
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val parts = label.split("\n")
            Text(
                text = parts[0],
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            if (parts.size > 1) {
                Text(
                    text = parts[1],
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }

        Text(
            text = ">",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.clickable {
                onDateChange(selectedDate.plusDays(1))
            }
        )
    }
}

/* -------------------------- Tabs za Doručak/Ručak/Večera -------------------------- */

@Composable
private fun MealTypeTabs(
    selectedMealType: String,
    onMealTypeSelected: (String) -> Unit
) {
    val types = listOf("Doručak", "Ručak", "Večera")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        types.forEach { type ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable { onMealTypeSelected(type) }
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    text = type,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = if (type == selectedMealType)
                        FontWeight.Bold else FontWeight.Normal
                )
                if (type == selectedMealType) {
                    Spacer(Modifier.height(4.dp))
                    Surface(
                        modifier = Modifier
                            .height(3.dp)
                            .width(40.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {}
                }
            }
        }
    }
}

/* -------------------------- Lista menija -------------------------- */

@Composable
private fun DailyMenuList(
    menus: List<DailyMenu>,
    selectedDetails: MenuDetails?,
    onMenuClick: (DailyMenu) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(menus) { menu ->
            val isExpanded = selectedDetails?.id == menu.menuId
            val meals = if (isExpanded) selectedDetails?.meals else null

            MenuCard(
                menu = menu,
                isExpanded = isExpanded,
                meals = meals,
                onHeaderClick = { onMenuClick(menu) }
            )
        }
    }
}

/* -------------------------- Stanja: loading / prazno / greška -------------------------- */

@Composable
private fun LoadingIndicator() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun EmptyState(message: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = message)
    }
}

@Composable
private fun ErrorBox(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = message, color = MaterialTheme.colorScheme.error)
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Pokušaj ponovno",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.clickable { onRetry() }
        )
    }
}