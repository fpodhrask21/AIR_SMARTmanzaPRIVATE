package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.HomeViewModel
import kotlin.math.roundToInt

@Composable
fun HomePage(
    vm: HomeViewModel = viewModel()
) {
    val top by vm.topRecommendation.observeAsState(null)
    val loading by vm.isLoading.observeAsState(false)
    val error by vm.errorMessage.observeAsState(null)

    LaunchedEffect(Unit) {
        vm.loadTopRecommendation()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Home", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        if (loading) {
            CircularProgressIndicator()
            Spacer(Modifier.height(12.dp))
        }

        if (!error.isNullOrBlank()) {
            Text(error!!, color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
            Button(onClick = { vm.loadTopRecommendation() }) { Text("Pokušaj ponovno") }
            Spacer(Modifier.height(12.dp))
        }

        if (top == null && !loading && error.isNullOrBlank()) {
            Text("Trenutno nema preporuke.")
            return
        }

        top?.let { meal ->
            val pct = meal.goalMatchPercentage.coerceIn(0.0, 100.0)
            val progress = (pct / 100.0).toFloat()

            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Top preporuka", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))

                    Text(meal.name, style = MaterialTheme.typography.titleMedium)

                    if (meal.learnedFromPreferences) {
                        Spacer(Modifier.height(6.dp))
                        AssistChip(onClick = {}, label = { Text("Uči iz tvojih preferencija") })
                    }

                    Spacer(Modifier.height(8.dp))
                    Text("Kalorije: ${meal.calories} kcal • Protein: ${meal.protein}")

                    Spacer(Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Usklađenost s ciljem")
                        Text("${pct.roundToInt()}%")
                    }
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(progress = progress, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}
