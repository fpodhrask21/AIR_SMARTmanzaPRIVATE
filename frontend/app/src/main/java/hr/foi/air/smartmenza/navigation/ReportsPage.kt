package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.ui.theme.ReportForm
import hr.foi.air.smartmenza.ui.theme.components.ReportItem
import hr.foi.air.smartmenza.viewmodels.ReviewReportViewModel
import hr.foi.air.ws.models.CreateReport

@Composable
fun ReportsPage(
    viewModel: ReviewReportViewModel = viewModel(),
    loggedUserId: Int = 3
) {
    val reports by viewModel.reports.observeAsState(emptyList())
    var newReportReason by remember { mutableStateOf("") }
    var reviewIdToReport by remember { mutableStateOf<Int?>(null) }

    // Fetch pending reports
    LaunchedEffect(Unit) {
        viewModel.getPendingReports()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // HEADER
        item {
            Text("Pending Reports", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(16.dp))
        }

        // LIST ITEMS
        if (reports.isEmpty()) {
            item {
                Text("Nema novih prijava.", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(16.dp))
            }
        } else {
            items(reports) { report ->
                ReportItem(
                    report = report,
                    onResolve = { viewModel.resolveReport(report.id ?: 0) },
                    onReject = { viewModel.rejectReport(report.id ?: 0) },
                    onAddNewReport = {
                        reviewIdToReport = report.reviewId
                    }
                )
                Spacer(Modifier.height(12.dp))
            }
        }

        // REPORT FORM SECTION
        reviewIdToReport?.let { reviewId ->
            item {
                ReportForm(
                    reviewId = reviewId,
                    reason = newReportReason,
                    onReasonChange = { newReportReason = it },
                    onSend = {
                        viewModel.createReport(
                            CreateReport(
                                reviewId = reviewId,
                                reporterUserId = loggedUserId,
                                reason = newReportReason
                            )
                        )
                        newReportReason = ""
                        reviewIdToReport = null
                    },
                    onCancel = {
                        newReportReason = ""
                        reviewIdToReport = null
                    }
                )
            }
        }
    }
}

