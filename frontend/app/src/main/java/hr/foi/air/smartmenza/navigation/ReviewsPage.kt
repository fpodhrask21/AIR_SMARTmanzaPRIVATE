package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.ReviewsViewModel
import hr.foi.air.smartmenza.ui.theme.components.ReviewCard
import hr.foi.air.ws.models.Review

@Composable
fun ReviewsPage(viewModel: ReviewsViewModel = viewModel()) {
    val reviews by viewModel.reviews.observeAsState(emptyList())

    if (reviews.isEmpty()) {
        CircularProgressIndicator(
            modifier = Modifier.fillMaxSize()
        )
    } else {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            reviews.forEach { review ->
                ReviewCard(review = review)
            }
        }
    }
}