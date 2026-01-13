package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.Statistics

@Composable
fun MealStatCard(
    meal: Statistics,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(160.dp)
            .padding(8.dp)
    ) {
        // Placeholder za sliku
        Box(
            modifier = Modifier
                .height(100.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text("🍽️", style = MaterialTheme.typography.headlineLarge)
        }

        Spacer(Modifier.height(8.dp))

        meal.mealName?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2
            )
        }

        Spacer(Modifier.height(4.dp))

        Text(
            text = "⭐ ${meal.averageRating} (${meal.totalReviews})",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
