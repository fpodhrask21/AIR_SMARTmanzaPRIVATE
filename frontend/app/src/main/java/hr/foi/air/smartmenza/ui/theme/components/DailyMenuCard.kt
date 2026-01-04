package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    modifier: Modifier = Modifier,
    onMealClick: (Int) -> Unit
) {
    val meals = (menu.meals ?: emptyList())
        .sortedWith(compareBy({ mealRank(it.category) }, { it.name ?: "" }))

    val cardBg = Color(0xFFD9D9D9)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardBg)
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onHeaderClick() }
                    .padding(top = 12.dp, bottom = 6.dp, start = 12.dp, end = 12.dp)
            ) {
                Text(
                    text = menuTitle,
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(40.dp)
                )
            }

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 4.dp,
                color = Color.White
                )

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (meals.isEmpty()) {
                    Text("Nema stavki u meniju", style = MaterialTheme.typography.bodyMedium)
                    return@Column
                }

                if (!isExpanded) {
                    // collapsed: samo nazivi
                    meals.forEachIndexed { index, meal ->
                        Text(
                            text = meal.name ?: "",
                            modifier = Modifier.fillMaxWidth().padding(top = if(index == 0) 9.dp else 3.dp, bottom = if(index == meals.lastIndex) 9.dp else 0.dp ),
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = if (isMainDish(meal.category)) FontWeight.Bold else FontWeight.Normal,
                            color = Color.Black
                        )
                    }
                } else {
                    meals.forEachIndexed { index, meal ->
                        MealInMenuCard(
                            meal = meal,
                            onClick = {
                                val mealId = meal.id ?: return@MealInMenuCard
                                onMealClick(mealId)
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                        if (index != meals.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .background(Color.White)
                            )
                        }
                    }

                }
            }
        }
    }
}


