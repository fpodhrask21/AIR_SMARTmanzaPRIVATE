package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.MealCatalogViewModel
import hr.foi.air.smartmenza.viewmodels.MenuCatalogViewModel
import kotlinx.coroutines.launch

@Composable
fun CatalogPage(
    onCreateMenuClick: () -> Unit,
    onEditMenuClick: (menuId: Int) -> Unit,

    onMealClick: (mealId: Int) -> Unit,
    onCreateMealClick: () -> Unit,
    onEditMealClick: (mealId: Int) -> Unit,

    menuViewModel: MenuCatalogViewModel = viewModel(),
    mealViewModel: MealCatalogViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(0) } // 0=Meniji, 1=Jela

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val menuDeleteError by menuViewModel.deleteError.observeAsState(null)
    val mealDeleteError by mealViewModel.deleteError.observeAsState(null)

    // Load: menije odmah (start), jela kad prvi put otvoriš tab
    var menuLoaded by remember { mutableStateOf(false) }
    var mealLoaded by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        if (!menuLoaded) {
            menuViewModel.loadMenuCatalog()
            menuLoaded = true
        }
    }

    LaunchedEffect(selectedTab) {
        if (selectedTab == 1 && !mealLoaded) {
            mealViewModel.loadMealCatalog()
            mealLoaded = true
        }
    }

    // Snackbar: meniji
    LaunchedEffect(menuDeleteError) {
        val msg = menuDeleteError
        if (!msg.isNullOrBlank()) {
            scope.launch { snackbarHostState.showSnackbar(msg) }
            menuViewModel.deleteError.value = null
        }
    }

    // Snackbar: jela
    LaunchedEffect(mealDeleteError) {
        val msg = mealDeleteError
        if (!msg.isNullOrBlank()) {
            scope.launch { snackbarHostState.showSnackbar(msg) }
            mealViewModel.deleteError.value = null
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 12.dp,
                    end = 12.dp,
                    top = 12.dp
                )
        ) {

            SegmentedTabs(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )

            Spacer(Modifier.height(12.dp))

            if (selectedTab == 0) {
                MenuCatalogPage(
                    onCreateMenuClick = onCreateMenuClick,
                    onEditMenuClick = onEditMenuClick,
                    viewModel = menuViewModel
                )
            } else {
                MealCatalogPage(
                    onMealClick = onMealClick,
                    onCreateMealClick = onCreateMealClick,
                    onEditMealClick = onEditMealClick,
                    viewModel = mealViewModel
                )
            }
        }
    }
}

@Composable
fun SegmentedTabs(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(46.dp)
            .clip(RoundedCornerShape(23.dp))
            .background(Color(0xFFD9D9D9))
    ) {
        SegmentedTabItem(
            text = "Meniji",
            selected = selectedTab == 0,
            onClick = { onTabSelected(0) },
            modifier = Modifier.weight(1f)
        )

        SegmentedTabItem(
            text = "Jela",
            selected = selectedTab == 1,
            onClick = { onTabSelected(1) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun SegmentedTabItem(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(23.dp))
            .background(if (selected) Color.Black else Color(0xFFD6D9E2))
            .clickable { onClick() },
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(
            text = text,
            color = if (selected) Color.White else Color.Black,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
