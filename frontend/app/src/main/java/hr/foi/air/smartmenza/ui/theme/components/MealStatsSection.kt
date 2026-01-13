package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.Statistics

@Composable
fun MealStatsSection(
    title: String,
    meals: List<Statistics>
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(8.dp))

        LazyRow {
            items(meals) { meal ->
                MealStatCard(meal)
            }
        }
    }
}
