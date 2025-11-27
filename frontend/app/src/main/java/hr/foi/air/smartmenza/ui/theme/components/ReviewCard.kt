package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import hr.foi.air.smartmenza.ui.theme.Shapes
import hr.foi.air.smartmenza.ui.theme.Typography
import hr.foi.air.ws.models.Review

@Composable
fun ReviewCard(review: Review) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        shape = Shapes.medium
    ) {
        Column {
            Text(
                text = "Review ID: ${review.id}",
                style = Typography.titleSmall,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(review.comment!!)
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                Text("Naziv jela: $${review.mealName}")
                Text("Rating: ${review.rating}")
            }
        }
    }
}