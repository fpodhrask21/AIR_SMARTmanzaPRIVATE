package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.ui.theme.components.MenuCatalogCard
import hr.foi.air.smartmenza.viewmodels.MenuCatalogViewModel
import hr.foi.air.ws.models.MenuCatalogItem

@Composable
fun MenuCatalogPage(
    onCreateMenuClick: () -> Unit,
    onEditMenuClick: (menuId: Int) -> Unit,
    onDeleteMenuClick: (menuId: Int) -> Unit,
    viewModel: MenuCatalogViewModel = viewModel()
) {
    val menus by viewModel.filteredMenus.observeAsState(emptyList())
    val search by viewModel.searchQuery.observeAsState("")
    val isLoading by viewModel.isLoading.observeAsState(false)
    val error by viewModel.errorMessage.observeAsState(null)

    var selectedTab by remember { mutableStateOf(0) } // 0=Meniji, 1=Jela

    LaunchedEffect(Unit) {
        viewModel.loadMenuCatalog()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(12.dp))

        // Tabs
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Meniji") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Jela") }
            )
        }

        Spacer(Modifier.height(12.dp))

        // Search (samo za Meniji tab)
        OutlinedTextField(
            value = search,
            onValueChange = { viewModel.setSearchQuery(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Pretraži meni") },
            trailingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onCreateMenuClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kreiraj novi meni")
        }

        Spacer(Modifier.height(12.dp))

        if (isLoading) {
            Box(Modifier.fillMaxWidth(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator()
            }
            Spacer(Modifier.height(8.dp))
        }

        if (!error.isNullOrBlank()) {
            Text(text = error!!, color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
        }

        if (selectedTab == 0) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(menus, key = { it.menuId!! }) { menu ->
                    MenuCatalogCard(
                        menu = menu,
                        onEdit = { menu.menuId?.let { onEditMenuClick(it) } },
                        onDelete = { menu.menuId?.let { onDeleteMenuClick(it) } }
                    )
                }
            }
        } else {
            // Tab "Jela" - placeholder (kasnije implementiraš katalog jela)
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text("Katalog jela (nije implementirano)")
            }
        }
    }
}
