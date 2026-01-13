package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.helpers.PdfOpenHelper
import hr.foi.air.smartmenza.helpers.PdfStorageHelper
import hr.foi.air.smartmenza.ui.theme.components.DateRangePicker
import hr.foi.air.smartmenza.ui.theme.components.MealStatsSection
import hr.foi.air.smartmenza.ui.theme.components.ReviewsBarChart
import hr.foi.air.smartmenza.ui.theme.components.ReviewsPieChart
import hr.foi.air.smartmenza.viewmodels.StatisticsViewModel


@Composable
fun StatisticsPageUser(
    viewModel: StatisticsViewModel = viewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadMostReviewedMeals()
        viewModel.loadTopRatedMeals()
        viewModel.loadWorstRatedMeals()
    }

    val mostReviewed by viewModel.mostReviewed.collectAsState()
    val bestRated by viewModel.bestRated.collectAsState()
    val worstRated by viewModel.worstRated.collectAsState()

    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    // demo datumi
    var fromDate = "2025-01-01"
    var toDate = "2026-12-31"

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Statistika",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        Text("Razdoblje:", style = MaterialTheme.typography.titleMedium)

        Spacer(Modifier.height(8.dp))

        DateRangePicker(
            from = fromDate,
            to = toDate,
            onFromChange = { /* otvori DatePicker */ },
            onToChange = { /* otvori DatePicker */ }
        )

        Spacer(Modifier.height(16.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                viewModel.downloadPdf(fromDate, toDate) { pdfBytes ->
                    val file = PdfStorageHelper.savePdfToDocuments(
                        context,
                        "statistika_${fromDate}_$toDate.pdf",
                        pdfBytes
                    )
                    file?.let { PdfOpenHelper.openPdf(context, it) }
                }
            }
        ) {
            Text("Export statistike")
        }

        Spacer(Modifier.height(24.dp))

        if (loading) {
            CircularProgressIndicator()
            return@Column
        }

        error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
            return@Column
        }

        MealStatsSection(
            title = "Najpopularnija jela",
            meals = mostReviewed
        )

        Spacer(Modifier.height(24.dp))

        MealStatsSection(
            title = "Najbolje ocijenjena jela",
            meals = bestRated
        )

        Spacer(Modifier.height(24.dp))

        MealStatsSection(
            title = "Najgore ocijenjena jela",
            meals = worstRated
        )

        if (bestRated.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))

            Text(
                text = "Analiza najboljih jela",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(12.dp))

            ReviewsBarChart(statistics = bestRated)
        }

        if (worstRated.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))

            Text(
                text = "Udio recenzija – najgore ocijenjena jela",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(12.dp))

            ReviewsPieChart(statistics = worstRated)
        }


        Spacer(Modifier.height(32.dp))

        Text(
            text = "Dijagrami",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(16.dp))
    }
}

