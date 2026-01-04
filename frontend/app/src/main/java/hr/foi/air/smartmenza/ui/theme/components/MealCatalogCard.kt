package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.MealInMenu

@Composable
fun MealCatalogCard(
    meal: MealInMenu,
    modifier: Modifier = Modifier,
    onOpen: () -> Unit = {},
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
    val divider = Color.White
    val rowHeight = 135.dp
    val imageWidth = 135.dp
    val dividerThickness = 3.dp
    val radius = 18.dp

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(radius),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD6D9E2))
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            // ---------- Gornji dio: identičan kao MealInMenuCard ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(rowHeight)
                    .clickable { onOpen() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Slika (placeholder)
                Box(
                    modifier = Modifier
                        .width(imageWidth)
                        .fillMaxHeight()
                        .background(Color(0xFFB4C1D6)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = null,
                        tint = Color(0xFF9E9E9E),
                        modifier = Modifier.size(36.dp)
                    )
                }


                // Vertikalna bijela crta
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(dividerThickness)
                        .background(divider)
                )

                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1f)
                ) {
                    Text(
                        text = meal.name.orEmpty(),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp, end = 12.dp, top = 10.dp)
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .height(dividerThickness)
                            .background(divider)
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(dividerThickness)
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

            // ---------- Razmak / odvajanje prije gumba ----------
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dividerThickness)
                    .background(divider)
            )

            // ---------- Donji dio: gumbi ----------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onEdit,
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp),
                    shape = RoundedCornerShape(22.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3870FF))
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
                        .height(42.dp),
                    shape = RoundedCornerShape(22.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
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
