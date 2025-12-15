package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import hr.foi.air.smartmenza.ui.theme.utils.isMainDish
import hr.foi.air.smartmenza.ui.theme.utils.mealRank
import hr.foi.air.ws.models.MenuCatalogItem

@Composable
fun MenuCatalogCard(
    menu: MenuCatalogItem,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val meals = (menu.meals ?: emptyList())
        .sortedWith(compareBy({ mealRank(it.category) }, { it.name ?: "" }))

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD6D9E2)
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            /* ================== POPIS JELA ================== */
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 15.dp,
                        end = 15.dp,
                        top = 15.dp,
                        bottom = 11.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (menu.meals.isNullOrEmpty()) {
                    Text(
                        text = "Nema stavki u meniju",
                        style = MaterialTheme.typography.bodyLarge
                    )
                } else {
                    meals.forEach { meal ->
                        Text(
                            text = meal.name ?: "",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = if (isMainDish(meal.category)) FontWeight.Bold else FontWeight.Normal
                        )
                        Spacer(Modifier.height(3.dp))
                    }
                }
            }

            Divider(
                color = Color.White,
                thickness = 3.dp,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 12.dp,
                        end = 12.dp,
                        top = 12.dp,
                        bottom = 12.dp
                    ),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Button(
                    onClick = onEdit,
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF3870FF)
                    )
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Uredi",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = onDelete,
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD32F2F)
                    )
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Obriši",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

}


