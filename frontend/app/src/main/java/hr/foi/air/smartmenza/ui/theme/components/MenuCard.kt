package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.DailyMenu
import hr.foi.air.smartmenza.ui.theme.utils.mealRank
import hr.foi.air.smartmenza.ui.theme.utils.isMainDish


@Composable
fun MenuCard(
    menu: DailyMenu,
    menuTitle: String,
    isExpanded: Boolean,
    onHeaderClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val meals = (menu.meals ?: emptyList())
        .sortedWith(compareBy({ mealRank(it.category) }, { it.name ?: "" }))

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onHeaderClick() },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = menuTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = if (isExpanded) "▲" else "▼",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(Modifier.height(8.dp))

            if (!isExpanded) {
                if (meals.isEmpty()) {
                    Text("Nema stavki u meniju", style = MaterialTheme.typography.bodyMedium)
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        meals.forEach { meal ->
                            Text(
                                text = meal.name ?: "",
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (isMainDish(meal.category)) FontWeight.Bold else FontWeight.Normal
                            )
                            Spacer(Modifier.height(4.dp))
                        }
                    }

                }
            } else {
                Divider()
                Spacer(Modifier.height(8.dp))

                if (meals.isEmpty()) {
                    Text("Nema stavki u meniju", style = MaterialTheme.typography.bodyMedium)
                } else {
                    meals.forEach { meal ->
                        MealCard(meal = meal, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}
