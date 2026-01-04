package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.DailyMenuViewModel
import hr.foi.air.smartmenza.ui.theme.components.MenuCard
import hr.foi.air.ws.models.DailyMenu
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

private fun LocalDate.toApiString(): String = this.toString() // "yyyy-MM-dd"

@Composable
fun DailyMenuPage(
    onMealClick: (Int) -> Unit,
    viewModel: DailyMenuViewModel = viewModel()
) {
    val menus by viewModel.dailyMenus.observeAsState(emptyList())
    val isLoading by viewModel.isLoading.observeAsState(false)
    val errorMessage by viewModel.errorMessage.observeAsState(null)

    var selectedDate by rememberSaveable { mutableStateOf(LocalDate.now()) }
    var selectedMealType by rememberSaveable { mutableStateOf("Ručak") }

    // koji meni je otvoren (po MenuId)
    var expandedMenuId by rememberSaveable { mutableStateOf<Int?>(null) }

    LaunchedEffect(selectedDate, selectedMealType) {
        expandedMenuId = null // reset kad promijeniš datum/tip
        viewModel.loadDailyMenus(selectedDate.toApiString(), selectedMealType)
    }

    Column(modifier = Modifier.fillMaxSize()) {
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

        when {
            isLoading -> LoadingIndicator()

            !errorMessage.isNullOrBlank() -> ErrorBox(
                message = errorMessage!!,
                onRetry = { viewModel.loadDailyMenus(selectedDate.toApiString(), selectedMealType) }
            )

            menus.isEmpty() -> EmptyState("Trenutno nema dostupnog menija.")

            else -> DailyMenuList(
                menus = menus,
                expandedMenuId = expandedMenuId,
                onMenuClick = { menu ->
                    val id = menu.menuId ?: return@DailyMenuList
                    expandedMenuId = if (expandedMenuId == id) null else id
                },
                onMealClick = onMealClick
            )
        }
    }
}


/* ------------------------- Naslov ------------------------- */
@Composable
private fun Title() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(65.dp)
            .dropShadow(
                shape = RectangleShape,
                shadow = Shadow(
                    radius = 8.dp,
                    spread = 2.dp,
                    color = Color(0x40000000),
                    offset = DpOffset(x = 0.dp, 4.dp)
                )
            ),
        color = Color(0xFFD9D9D9)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 15.dp, bottom = 15.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Jelovnik",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Normal
            )
        }
    }
}


/* ------------------------- Navigacija po datumima ------------------------- */
@Composable
private fun DateSelector(
    selectedDate: LocalDate,
    onDateChange: (LocalDate) -> Unit
) {
    val today = LocalDate.now()
    val tomorrow = today.plusDays(1)
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.")

    val labelTop = when (selectedDate) {
        today -> "Danas"
        tomorrow -> "Sutra"
        else -> selectedDate.dayOfWeek
            .getDisplayName(TextStyle.FULL, Locale("hr"))
            .replaceFirstChar { it.uppercase() }
    }

    val labelBottom = if (selectedDate == today || selectedDate == tomorrow) {
        ""
    } else selectedDate.format(formatter)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 34.dp, bottom = 20.dp, start = 22.dp, end = 22.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.ChevronLeft,
            contentDescription = "Previous day",
            tint = Color.Gray,
            modifier = Modifier
                .size(44.dp)
                .clickable { onDateChange(selectedDate.minusDays(1)) }
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = labelTop,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            if (labelBottom.isNotBlank()) {
                Text(
                    text = labelBottom,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black
                )
            }
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "Next day",
            tint = Color.Gray,
            modifier = Modifier
                .size(44.dp)
                .clickable { onDateChange(selectedDate.plusDays(1)) }
        )
    }
}


/* -------------------------- Navigacija za obroke - Doručak/Ručak/Večera -------------------------- */
@Composable
private fun MealTypeTabs(
    selectedMealType: String,
    onMealTypeSelected: (String) -> Unit
) {
    val types = listOf("Doručak", "Ručak", "Večera")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .dropShadow(
                shape = RectangleShape,
                shadow = Shadow(
                    radius = 4.dp,
                    spread = 1.dp,
                    color = Color(0x40000000),
                    offset = DpOffset(x = 0.dp, 7.dp)
                )
            )
            .background(Color(0xfffafafa))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
        ) {
            types.forEach { type ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onMealTypeSelected(type) }
                        .padding(top = 10.dp)
                ) {
                    Text(
                        text = type,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (type == selectedMealType) FontWeight.Bold else FontWeight.Normal,
                        color = if (type == selectedMealType) Color.Black else Color.Gray,
                        maxLines = 1
                    )

                    Spacer(Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .height(4.dp)
                            .fillMaxWidth()
                            .background(if (type == selectedMealType) Color.Black else Color.Transparent)
                    )
                }
            }
        }

    }
}


/* -------------------------- Lista menija -------------------------- */
@Composable
private fun DailyMenuList(
    menus: List<DailyMenu>,
    expandedMenuId: Int?,
    onMenuClick: (DailyMenu) -> Unit,
    onMealClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 12.dp)
    ) {
        itemsIndexed(menus, key = { _, item -> item.menuId ?: 0 }) { index, menu ->
            val isExpanded = expandedMenuId == menu.menuId
            val title = "Meni ${index + 1}"

            MenuCard(
                menu = menu,
                menuTitle = title,
                isExpanded = isExpanded,
                onHeaderClick = { onMenuClick(menu) },
                onMealClick = { mealId ->
                    onMealClick(mealId)
                }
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