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
import hr.foi.air.smartmenza.ui.theme.components.MealCatalogCard
import hr.foi.air.smartmenza.viewmodels.MealCatalogViewModel
import hr.foi.air.ws.models.MealInMenu

@Composable
fun MealCatalogPage(
    onMealClick: (Int) -> Unit,
    onCreateMealClick: () -> Unit,
    onEditMealClick: (Int) -> Unit,
    viewModel: MealCatalogViewModel = viewModel()
) {
    val meals by viewModel.filteredMeals.observeAsState(emptyList())
    val search by viewModel.searchQuery.observeAsState("")
    val isLoading by viewModel.isLoading.observeAsState(false)
    val error by viewModel.errorMessage.observeAsState(null)

    val deleteInProgress by viewModel.deleteInProgress.observeAsState(false)

    var mealToDelete by remember { mutableStateOf<MealInMenu?>(null) }

    OutlinedTextField(
        value = search,
        onValueChange = { viewModel.setSearchQuery(it) },
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Pretraži jelo") },
        trailingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        singleLine = true
    )

    Spacer(Modifier.height(12.dp))

    Button(
        onClick = onCreateMealClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(26.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD6D9E2))
    ) {
        Text(
            text = "Kreiraj novo jelo",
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

    if (deleteInProgress) {
        Text(text = "Brisanje u tijeku...", color = Color.Gray)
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
        items(meals, key = { it.id ?: 0 }) { meal ->
            MealCatalogCard(
                meal = meal,
                onOpen = { meal.id?.let(onMealClick) },
                onEdit = { meal.id?.let(onEditMealClick) },
                onDelete = { mealToDelete = meal }
            )
        }
    }

    // Confirm delete dialog
    mealToDelete?.let { meal ->
        AlertDialog(
            onDismissRequest = { mealToDelete = null },
            title = { Text("Potvrda brisanja") },
            text = { Text("Jeste li sigurni da želite obrisati ovo jelo?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        val id = meal.id ?: return@TextButton
                        viewModel.deleteMeal(id)
                        mealToDelete = null
                    }
                ) {
                    Text("Obriši", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { mealToDelete = null }) {
                    Text("Odustani")
                }
            }
        )
    }
}

