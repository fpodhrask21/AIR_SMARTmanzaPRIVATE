package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.Report

@Composable
fun ReportItem(
    report: Report,
    onResolve: () -> Unit,
    onReject: () -> Unit,
    onAddNewReport: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.primary, MaterialTheme.shapes.medium)
            .padding(12.dp)
    ) {
        Text("Report ID: ${report.id}")
        Text("Review ID: ${report.reviewId}")
        Text("Razlog: ${report.reason}")
        Text("Reporter User ID: ${report.reporterUserId}")
        Spacer(Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onResolve) {
                Text("Resolve")
            }
            Button(onClick = onReject) {
                Text("Reject")
            }
            Button(onClick = onAddNewReport) {
                Text("Dodaj novi report")
            }
        }
    }
}
