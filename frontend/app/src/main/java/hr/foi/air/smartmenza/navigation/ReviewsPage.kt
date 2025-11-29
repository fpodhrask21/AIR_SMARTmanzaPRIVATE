package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.ReviewsViewModel
import hr.foi.air.smartmenza.ui.theme.components.ReviewCard
import hr.foi.air.ws.models.Review

@Composable
fun ReviewsPage(
    viewModel: ReviewsViewModel = viewModel()
) {
    val reviews by viewModel.reviews.observeAsState(emptyList())

    var inputMealId by remember { mutableStateOf("") }

    // Fields for new review
    var userId by remember { mutableStateOf("") }
    var mealId by remember { mutableStateOf("") }
    var comment by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        // -------------------------
        // 1) FORM FOR NEW REVIEW
        // -------------------------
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

        OutlinedTextField(
            value = rating,
            onValueChange = { rating = it },
            label = { Text("Rating (1-5)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val review = Review(
                    id = 0,
                    userId = userId.toIntOrNull() ?: 0,
                    mealId = mealId.toIntOrNull() ?: 0,
                    comment = comment,
                    rating = rating.toIntOrNull() ?: 0,
                    date = "",
                    firstName = "",
                    lastName = "",
                    mealName = ""
                )
                viewModel.createReview(review)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Pošalji recenziju")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // -------------------------
        // 2) LOAD REVIEWS SECTION
        // -------------------------

        Text("Prikaz recenzija", style = MaterialTheme.typography.titleMedium)

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = inputMealId,
            onValueChange = { inputMealId = it },
            label = { Text("ID jela") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                val id = inputMealId.toIntOrNull()
                if (id != null) {
                    viewModel.loadReviews(id)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Prikaži recenzije")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // -------------------------
        // 3) REVIEWS LIST
        // -------------------------

        if (reviews.isEmpty()) {
            Text("Nema recenzija za ovo jelo.", modifier = Modifier.padding(8.dp))
        } else {
            reviews.forEach { review ->
                ReviewCard(review = review)
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}


