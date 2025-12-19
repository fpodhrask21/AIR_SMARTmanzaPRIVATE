package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.MealInMenu

@Composable
fun MealInMenuCard(
    meal: MealInMenu,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val bg = Color(0xFFD9D9D9)
    val divider = Color.White
    val rowHeight = 135.dp
    val imageWidth = 135.dp
    val dividerThickness = 3.dp

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(rowHeight)
            .background(bg)
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Lijevo: slika (placeholder)
        Box(
            modifier = Modifier
                .width(imageWidth)
                .fillMaxHeight()
                .background(Color.Yellow)
        )

        // Vertikalni divider
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(dividerThickness)
                .background(divider)
        )

        // Desno: sve u jednom stupcu (bez weight)
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)
        ) {
            // Naziv
            Text(
                text = meal.name.orEmpty(),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 12.dp, top = 10.dp)
            )

            // Divider ispod naziva (samo desna strana)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .height(dividerThickness)
                    .background(divider)
            )

            // kcal / proteini + rating
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "${meal.calories ?: 0} kcal",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Proteini: ${meal.proteins ?: 0}g",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.height(2.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = String.format("%.1f", (meal.averageRating ?: 0.0)),
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("⭐", fontSize = MaterialTheme.typography.bodyMedium.fontSize)
                    Spacer(Modifier.width(6.dp))
                    Text(text = "(${meal.reviewCount ?: 0})")
                }
            }
        }
    }
}

