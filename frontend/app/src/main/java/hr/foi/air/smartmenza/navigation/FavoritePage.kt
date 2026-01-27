package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import hr.foi.air.smartmenza.viewmodels.FavoritesViewModel
import hr.foi.air.ws.models.Meal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesPage(
    userId: Int,
    onBack: () -> Unit,
    onMealClick: (Int) -> Unit,
    viewModel: FavoritesViewModel = viewModel()
) {
    var showDialog by remember { mutableStateOf(false) }
    var mealToDelete by remember { mutableStateOf<Meal?>(null) }

    val meals by viewModel.favorites.observeAsState(emptyList())
    val isLoading by viewModel.isLoading.observeAsState(false)

    LaunchedEffect(Unit) { viewModel.loadFavorites(userId) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Moji Favoriti") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ChevronLeft, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        if (showDialog && mealToDelete != null) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text(text = "Uklanjanje favorita") },
                text = { Text("Jeste li sigurni da želite ukloniti jelo '${mealToDelete?.name}' iz svojih favorita?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.removeFavorite(userId, mealToDelete?.id ?: 0)
                            showDialog = false
                            mealToDelete = null
                        }
                    ) {
                        Text("Ukloni", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Odustani")
                    }
                }
            )
        }
        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(modifier = Modifier.padding(padding).fillMaxSize()) {


                if (meals.isEmpty() && !isLoading) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            modifier = Modifier.size(100.dp),
                            tint = Color.LightGray
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Vaša lista favorita je prazna",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.Gray
                        )
                        Text(
                            text = "Dodajte jela koja vam se sviđaju!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.LightGray
                        )
                    }
                } else {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(meals) { meal ->
                            val correctedImageUrl = meal.imageUrl?.replace("localhost", "10.0.2.2")
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                                    .clickable { onMealClick(meal.id ?: 0) },
                                shape = RoundedCornerShape(12.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    AsyncImage(
                                        model = correctedImageUrl,
                                        contentDescription = null,
                                        modifier = Modifier
                                            .size(80.dp)
                                            .clip(RoundedCornerShape(8.dp)),
                                        contentScale = ContentScale.Crop,
                                        error = androidx.compose.ui.res.painterResource(android.R.drawable.stat_notify_error)
                                    )

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = meal.name ?: "",
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        Text(
                                            text = meal.category ?: "",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color.Gray
                                        )
                                    }


                                    IconButton(
                                        onClick = {
                                            mealToDelete = meal
                                            showDialog = true
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Ukloni",
                                            tint = Color.Red
                                        )
                                    }
                                }
                            }
                        }
                    }

                }
            }
        }
    }
}
