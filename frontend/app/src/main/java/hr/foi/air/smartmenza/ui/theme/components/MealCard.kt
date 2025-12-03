package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.MealInMenu

@Composable
fun MealCard(
    meal: MealInMenu,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tu lijevo ide slika
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray)
            ) {
                // Dodat sliku iz meal.imageUrl
            }

            Spacer(Modifier.width(12.dp))

            // Desno - tekst
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = meal.name ?: "",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "${meal.calories ?: 0} kcal   |   Proteini: ${meal.proteins ?: 0} g",
                    style = MaterialTheme.typography.bodySmall
                )

                Spacer(Modifier.height(2.dp))

                Text(
                    text = "Ocjena: ${meal.averageRating ?: 0.0} (${meal.reviewCount ?: 0})",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}