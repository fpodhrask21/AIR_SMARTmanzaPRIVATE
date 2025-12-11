package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.ui.theme.components.ReviewCard
import hr.foi.air.smartmenza.viewmodels.ReviewReportViewModel
import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate

@Preview
@Composable
fun ReviewsPage(
    viewModel: ReviewReportViewModel = viewModel()
) {
    val reviews by viewModel.reviews.observeAsState(emptyList())
    val reports by viewModel.reports.observeAsState(emptyList())

    var inputMealId by remember { mutableStateOf("") }
    var selectedReview by remember { mutableStateOf<Review?>(null) }

    // Fields for new review
    var userId by remember { mutableStateOf("") }
    var mealId by remember { mutableStateOf("") }
    var comment by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("") }

    //for sorting
    var expanded by remember { mutableStateOf(false) }
    var selectedSortText by remember { mutableStateOf("Bez sortiranja") }
    var selectedSortId by remember { mutableStateOf(0) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // ---------- NOVA RECENZIJA ----------
        Text("Dodaj novu recenziju", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = userId,
            onValueChange = { userId = it },
            label = { Text("User ID") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = mealId,
            onValueChange = { mealId = it },
            label = { Text("Meal ID") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = comment,
            onValueChange = { comment = it },
            label = { Text("Komentar") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Ocjena:", style = MaterialTheme.typography.bodyMedium)
        var ratingInt = rating.toIntOrNull() ?: 0
        Row {
            (1..5).forEach { star ->
                Icon(
                    imageVector = if (star <= ratingInt) Icons.Filled.Star else Icons.Filled.StarBorder,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp).clickable { rating = star.toString() }
                        .padding(4.dp)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                val review = ReviewCreate(
                    userId = userId.toIntOrNull() ?: 0,
                    mealId = mealId.toIntOrNull() ?: 0,
                    comment = comment,
                    rating = rating.toIntOrNull() ?: 0
                )
                viewModel.createReview(review)
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Pošalji recenziju") }

        Spacer(modifier = Modifier.height(24.dp))

        // ---------- PRIKAZ RECENZIJA ----------
        Text("Prikaz recenzija", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = inputMealId,
            onValueChange = { inputMealId = it },
            label = { Text("ID jela") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        // =============================
        //   SEGMENTED BUTTON SORT
        // =============================

        val sortOptions = listOf(
            "Bez" to 0,
            "Datum ↑" to 1,
            "Datum ↓" to 2,
            "Ocjena ↑" to 3,
            "Ocjena ↓" to 4
        )

        Text("Sortiraj recenzije", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(6.dp))

        SingleChoiceSegmentedButtonRow(
            modifier = Modifier.fillMaxWidth()
        ) {
            sortOptions.forEachIndexed { index, (label, id) ->

                SegmentedButton(
                    selected = selectedSortId == id,
                    onClick = { selectedSortId = id },
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = sortOptions.size
                    )
                ) {
                    Text(label)
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                inputMealId.toIntOrNull()?.let {
                    viewModel.getReviews(it, selectedSortId)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Prikaži recenzije")
        }

        Spacer(Modifier.height(16.dp))

            if (reviews.isEmpty()) {
                Text("Nema recenzija za ovo jelo.", modifier = Modifier.padding(8.dp))
            } else {
                reviews.forEach { review ->
                    ReviewCard(
                        review = review,
                        onEditClick = { selectedReview = review },
                        onDeleteClick = { viewModel.deleteReview(review.mealId, review.userId) },
                        onReportClick = {
                            viewModel.createReport(
                                CreateReport(
                                    reviewId = review.id ?: 0,
                                    reporterUserId = 1, // ID prijavitelja
                                    reason = "Neprimjeren komentar"
                                )
                            )
                        }
                    )

                    // ---------- PRIKAZ REPORTOVA ZA OVAJ REVIEW ----------
                    reports.filter { it.reviewId == review.id }.forEach { report ->
                        Row(modifier = Modifier.fillMaxWidth().padding(4.dp)) {
                            Text("Report: ${report.reason}", modifier = Modifier.weight(1f))
                            Button(onClick = {
                                viewModel.rejectReport(
                                    report.id ?: 0
                                )
                            }) { Text("Reject") }
                            Button(onClick = {
                                viewModel.resolveReport(
                                    report.id ?: 0
                                )
                            }) { Text("Resolve") }
                        }
                    }

                    Spacer(Modifier.height(8.dp))
                }
            }

            // ---------- UREDI RECENZIJU ----------
            selectedReview?.let { reviewToEdit ->
                var updateUserId by remember { mutableStateOf(reviewToEdit.userId.toString()) }
                var updateMealId by remember { mutableStateOf(reviewToEdit.mealId.toString()) }
                var updateComment by remember { mutableStateOf(reviewToEdit.comment.toString()) }
                var updateRating by remember { mutableStateOf(reviewToEdit.rating.toString()) }

                Text("Uredi recenziju", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = updateUserId,
                    onValueChange = { updateUserId = it },
                    label = { Text("User ID") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = updateMealId,
                    onValueChange = { updateMealId = it },
                    label = { Text("Meal ID") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = updateComment,
                    onValueChange = { updateComment = it },
                    label = { Text("Komentar") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = updateRating,
                    onValueChange = { updateRating = it },
                    label = { Text("Rating (1-5)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {
                        val updated = ReviewCreate(
                            userId = updateUserId.toIntOrNull() ?: 0,
                            mealId = updateMealId.toIntOrNull() ?: 0,
                            comment = updateComment,
                            rating = updateRating.toIntOrNull() ?: 0
                        )
                        reviewToEdit.id?.let { id ->
                            viewModel.updateReview(
                                id,
                                updated
                            ); selectedReview = null
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Spremi promjene") }

                Spacer(Modifier.height(24.dp))
            }
        }
    }



