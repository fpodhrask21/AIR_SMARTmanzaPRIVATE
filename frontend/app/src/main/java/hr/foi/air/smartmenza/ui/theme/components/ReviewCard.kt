package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.Review

@Composable
fun ReviewCard(
    review: Review,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onReportClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text("ID recenzije: ${review.id}")
        Text("Datum: ${review.date}")
        Text("Korisnik: ${review.userId}")
        Text("Ime: ${review.firstName}")
        Text("Prezime: ${review.lastName}")
        Text("Jelo ID: ${review.mealId}")
        Text("Ocjena: ${review.rating}")
        Text("Komentar: ${review.comment}")

        Spacer(Modifier.height(6.dp))

        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Uredi")
        }

        Spacer(Modifier.height(4.dp))

        Button(
            onClick = onDeleteClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Obriši")
        }

        Button(
            onClick = onReportClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Prijavi")
        }

    }
}

