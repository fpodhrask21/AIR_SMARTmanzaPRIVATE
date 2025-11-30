package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
fun ReviewCard(
    review: Review,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text("ID: ${review.id}")
        Text("User: ${review.userId}")
        Text("Meal: ${review.mealId}")
        Text("Rating: ${review.rating}")
        Text("Komentar: ${review.comment}")

        Spacer(Modifier.height(6.dp))

        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Uredi")
        }

        Spacer(Modifier.height(4.dp))

        Button(
            onClick = onDeleteClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Obriši")
        }
    }
}

