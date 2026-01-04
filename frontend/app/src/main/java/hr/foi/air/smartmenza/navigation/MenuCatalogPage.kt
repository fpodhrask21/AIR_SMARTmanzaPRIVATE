package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.ui.theme.components.MenuCatalogCard
import hr.foi.air.smartmenza.viewmodels.MenuCatalogViewModel
import hr.foi.air.ws.models.MenuCatalogItem

@Composable
fun MenuCatalogPage(
    onCreateMenuClick: () -> Unit,
    onEditMenuClick: (menuId: Int) -> Unit,
    viewModel: MenuCatalogViewModel = viewModel()
) {
    val menus by viewModel.filteredMenus.observeAsState(emptyList())
    val search by viewModel.searchQuery.observeAsState("")
    val isLoading by viewModel.isLoading.observeAsState(false)
    val error by viewModel.errorMessage.observeAsState(null)

    var menuToDelete by remember { mutableStateOf<MenuCatalogItem?>(null) }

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
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(26.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD6D9E2))
    ) {
        Text(
            text = "Kreiraj novi meni",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }

    Spacer(Modifier.height(12.dp))

    if (isLoading) {
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        Spacer(Modifier.height(8.dp))
    }

    if (!error.isNullOrBlank()) {
        Text(text = error!!, color = MaterialTheme.colorScheme.error)
        Spacer(Modifier.height(8.dp))
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(menus, key = { it.menuId ?: 0 }) { menu ->
            MenuCatalogCard(
                menu = menu,
                onEdit = { menu.menuId?.let { onEditMenuClick(it) } },
                onDelete = { menuToDelete = menu }
            )
        }
    }

    // Confirm delete dialog
    menuToDelete?.let { menu ->
        AlertDialog(
            onDismissRequest = { menuToDelete = null },
            title = { Text("Potvrda brisanja") },
            text = { Text("Jeste li sigurni da želite obrisati ovaj meni?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        val id = menu.menuId ?: return@TextButton
                        viewModel.deleteMenu(id)
                        menuToDelete = null
                    }
                ) {
                    Text("Obriši", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { menuToDelete = null }) {
                    Text("Odustani")
                }
            }
        )
    }
}
