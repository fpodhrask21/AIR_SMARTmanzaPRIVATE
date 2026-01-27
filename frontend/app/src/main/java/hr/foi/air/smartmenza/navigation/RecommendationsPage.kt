package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.RecommendationsViewModel
import hr.foi.air.ws.models.RecommendedMealDto
import kotlin.math.roundToInt

@Composable
fun RecommendationsPage(
    viewModel: RecommendationsViewModel = viewModel()
) {
    val list by viewModel.recommendations.observeAsState(emptyList())
    val loading by viewModel.isLoading.observeAsState(false)
    val error by viewModel.errorMessage.observeAsState(null)

    LaunchedEffect(Unit) {
        viewModel.loadRecommendations()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Preporuke", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        if (loading) {
            Box(modifier = Modifier.fillMaxWidth()) {
                CircularProgressIndicator()
            }
            Spacer(Modifier.height(12.dp))
        }

        if (!error.isNullOrBlank()) {
            Text(error!!, color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
            Button(onClick = { viewModel.loadRecommendations() }) {
                Text("Pokušaj ponovno")
            }
            Spacer(Modifier.height(12.dp))
        }

        if (!loading && error.isNullOrBlank() && list.isEmpty()) {
            Text("Nema preporuka za prikaz.")
            return
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(list) { meal ->
                RecommendationCard(meal)
            }
        }
    }
}

@Composable
private fun RecommendationCard(meal: RecommendedMealDto) {
    val pct = meal.goalMatchPercentage.coerceIn(0.0, 100.0)
    val pctText = "${kotlin.math.round(pct).toInt()}%"
    val progress = (pct / 100.0).toFloat()

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(meal.name, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))

            if (meal.learnedFromPreferences) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Uči iz tvojih preferencija",
                    style = MaterialTheme.typography.labelMedium
                )
            }

            Text(
                text = "Kalorije: ${meal.calories} kcal • Protein: ${meal.protein}",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Usklađenost s ciljem", style = MaterialTheme.typography.bodyMedium)
                Text(pctText, style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(Modifier.height(6.dp))
            if (!meal.hasGoal) {
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Postavite nutritivne ciljeve da bi se usklađenost mogla izračunati.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                // postojeći progress UI
            }

        }
    }
}
