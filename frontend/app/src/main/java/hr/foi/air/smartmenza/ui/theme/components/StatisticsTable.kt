package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.Statistics

@Composable
fun StatisticsTable(items: List<Statistics>) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Jelo", fontWeight = FontWeight.Bold)
            Text("Prosjek", fontWeight = FontWeight.Bold)
            Text("Recenzije", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(8.dp))

        items.forEach { stat ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                stat.mealName?.let { Text(it) }
                Text(String.format("%.2f", stat.averageRating))
                Text(stat.totalReviews.toString())
            }
            Divider()
        }
    }
}
