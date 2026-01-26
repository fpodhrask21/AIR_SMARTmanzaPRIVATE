package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import hr.foi.air.smartmenza.ui.theme.components.AddReviewDialog
import hr.foi.air.smartmenza.ui.theme.components.EditReviewDialog
import hr.foi.air.smartmenza.ui.theme.components.ReportReviewDialog
import hr.foi.air.smartmenza.viewmodels.MealViewModel
import hr.foi.air.smartmenza.viewmodels.ReviewReportViewModel
import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate

@Composable
fun MealPage(
    mealId: Int,
    onBack: () -> Unit,
    viewModel: MealViewModel = viewModel(),
    reviewViewModel: ReviewReportViewModel = viewModel()
) {
    val meal by viewModel.meal.observeAsState(null)
    val isLoading by viewModel.isLoading.observeAsState(false)
    val errorMessage by viewModel.errorMessage.observeAsState(null)
    val reviews by reviewViewModel.reviews.observeAsState(emptyList())

    val currentUserId = 3
    var showEditDialog by remember {mutableStateOf(false) }
    var reviewToEdit by remember { mutableStateOf<Review?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    var showReportDialog by remember { mutableStateOf(false) }
    var reviewToReport by remember { mutableStateOf<Review?>(null) }

    LaunchedEffect(mealId) {
        viewModel.loadMeal(mealId)
        reviewViewModel.getReviews(mealId, sortId = 1)
    }

    Column(modifier = Modifier.fillMaxSize()) {

        // Top bar (title = naziv jela)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(Color(0xFFD9D9D9))
        ) {
            Icon(
                imageVector = Icons.Default.ChevronLeft,
                contentDescription = "Back",
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 16.dp)
                    .size(40.dp)
                    .clickable { onBack() },
                tint = Color.Gray
            )

            Text(
                text = meal?.name ?: "",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.align(Alignment.Center)
            )
        }


        when {
            isLoading -> Box(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            !errorMessage.isNullOrBlank() -> Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = errorMessage!!, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Pokušaj ponovno",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable { viewModel.loadMeal(mealId) }
                )
            }

            meal == null -> Box(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 25.dp),
                contentAlignment = Alignment.Center
            ) { Text("Jelo nije pronađeno.") }

            else -> {
                val m = meal!!
                val nv = m.nutritionalValue

                // Scrollable content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(start = 35.dp, end = 35.dp, top = 35.dp, bottom = 25.dp)
                ) {
                    val correctedImageUrl = m.imageUrl?.replace("localhost", "10.0.2.2")

                    AsyncImage(
                        model = correctedImageUrl,
                        contentDescription = "Slika jela",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop,
                        // Placeholder dok se slika učitava
                        placeholder = androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_gallery),
                        // Slika koja se prikazuje ako dođe do greške
                        error = androidx.compose.ui.res.painterResource(android.R.drawable.stat_notify_error)
                    )

                    Spacer(Modifier.height(25.dp))

                    // Rating + kcal red (kao u figmi)
                    val avg = m.averageRating ?: 0.0
                    val cnt = m.reviewsCount ?: 0

                    val caloriesText = "${(nv?.calories ?: 0.0).toInt()} kcal"

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 5.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = String.format("%.1f", avg),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(10.dp))
                            Text("⭐", style = MaterialTheme.typography.headlineMedium)
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = "($cnt)",
                                style = MaterialTheme.typography.headlineMedium
                            )
                        }

                        Text(
                            text = caloriesText,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color(0xFF8A8A8A)
                        )
                    }


                    Spacer(Modifier.height(20.dp))

                    // Opis
                    Text(
                        text = m.description ?: "-",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = MaterialTheme.typography.bodyLarge.fontSize * 1.1
                        ),
                        modifier = Modifier.padding(top = 4.dp)
                    )


                    Spacer(Modifier.height(30.dp))

                    // Nutritivne vrijednosti (bez naslova)
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        NutritionRow(label = "Masti", value = "${(nv?.fat ?: 0.0).toInt()}g")
                        NutritionRow(label = "Proteini", value = "${(nv?.protein ?: 0.0).toInt()}g")
                    }

                    Spacer(Modifier.height(30.dp))

                    // Favorite gumb (kao u figmi)
                    Button(
                        onClick = { /* TODO: favorite toggle endpoint */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF2F2F2)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color(0xFFE53935)
                        )
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = if (m.isFavorite == true) "U favoritima" else "Dodaj u favorite",
                            fontSize = MaterialTheme.typography.titleSmall.fontSize,
                            color = Color.Black
                        )
                    }

                    Spacer(Modifier.height(18.dp))

                    //Dominik -  Recenzija i kalorije
                    val myReview = reviews.firstOrNull { it.userId == currentUserId }
                    val otherReviews = reviews.filter { it.userId != currentUserId }

                    if (myReview == null) {
                        Button(
                            onClick = { showAddDialog = true },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Dodaj svoju recenziju")
                        }
                    }

                    myReview?.let { r ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFE8F5E9) // svijetlo zeleno
                            ),
                            border = BorderStroke(2.dp, Color(0xFF4CAF50))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {

                                Text(
                                    text = "Tvoja recenzija",
                                    color = Color(0xFF2E7D32),
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(Modifier.height(8.dp))

                                // EDIT / DELETE (već imaš)
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    TextButton(onClick = {
                                        reviewToEdit = r
                                        showEditDialog = true
                                    }) {
                                        Text("Uredi")
                                    }

                                    TextButton(onClick = {
                                        reviewViewModel.deleteReview(mealId, r.userId)
                                    }) {
                                        Text("Obriši", color = MaterialTheme.colorScheme.error)
                                    }
                                }

                                ReviewContent(r)
                            }
                        }
                    }

                    otherReviews.forEach { r ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF2F2F2))
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = {
                                    reviewToReport = r
                                    showReportDialog = true
                                }) {
                                    Text("Prijavi")
                                }
                            }


                            Column(modifier = Modifier.padding(16.dp)) {
                                ReviewContent(r)
                            }
                        }
                    }

                    if (showAddDialog) {
                        AddReviewDialog(
                            onDismiss = { showAddDialog = false },
                            onSave = { rating, comment ->

                                reviewViewModel.createReview(
                                    ReviewCreate(
                                        mealId = mealId,
                                        userId = currentUserId,
                                        rating = rating,
                                        comment = comment
                                    )
                                )

                                showAddDialog = false
                            }
                        )
                    }

                    if (showEditDialog && reviewToEdit != null) {
                        EditReviewDialog(
                            review = reviewToEdit!!,
                            mealId = mealId,
                            onDismiss = {
                                showEditDialog = false
                                reviewToEdit = null
                            },
                            onSave = { newRating, newComment ->

                                reviewViewModel.updateReview(
                                    reviewId = reviewToEdit!!.id!!,
                                    body = ReviewCreate(
                                        mealId = mealId,
                                        userId = reviewToEdit!!.userId!!,
                                        rating = newRating,
                                        comment = newComment
                                    )
                                )

                                showEditDialog = false
                                reviewToEdit = null
                            }
                        )
                    }

                    if (showReportDialog && reviewToReport != null) {
                        ReportReviewDialog(
                            review = reviewToReport!!,
                            onDismiss = {
                                showReportDialog = false
                                reviewToReport = null
                            },
                            onSubmit = { reason ->

                                reviewViewModel.createReport(
                                    CreateReport(
                                        reviewId = reviewToReport!!.id!!,
                                        reporterUserId = currentUserId,
                                        reason = reason
                                    )
                                )

                                showReportDialog = false
                                reviewToReport = null
                            }
                        )
                    }

                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun ReviewContent(r: Review) {


    Text(
        text = "${r.firstName.orEmpty()} ${r.lastName.orEmpty()}".trim(),
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.SemiBold
    )

    Spacer(Modifier.height(8.dp))

    val rating = (r.rating ?: 0).coerceIn(0, 5)
    Row {
        repeat(5) { index ->
            Text(
                text = if (index < rating) "⭐" else "☆",
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }

    Spacer(Modifier.height(8.dp))

    Text(
        text = r.comment.orEmpty(),
        style = MaterialTheme.typography.bodyLarge,
        color = Color(0xFF4A4A4A)
    )
}


@Composable
private fun NutritionRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = MaterialTheme.typography.bodyLarge.fontSize * 1.1
            )
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = MaterialTheme.typography.bodyLarge.fontSize * 1.1
            )
        )
    }
}
