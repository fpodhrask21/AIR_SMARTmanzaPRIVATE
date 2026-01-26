package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.Review

@Composable
fun EditReviewDialog(
    review: Review,
    mealId: Int,
    onDismiss: () -> Unit,
    onSave: (rating: Int, comment: String) -> Unit
) {
    var rating by remember { mutableStateOf(review.rating ?: 0) }
    var comment by remember { mutableStateOf(review.comment.orEmpty()) }

    AlertDialog(
        onDismissRequest = { onDismiss() },
        title = {
            Text(text = "Uredi recenziju")
        },
        text = {
            Column {

                // ⭐ Rating selector
                Text(text = "Ocjena")
                Spacer(Modifier.height(6.dp))

                Row {
                    repeat(5) { index ->
                        Text(
                            text = if (index < rating) "⭐" else "☆",
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier
                                .clickable {
                                    rating = index + 1
                                }
                                .padding(4.dp)
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                // 💬 Comment input
                OutlinedTextField(
                    value = comment,
                    onValueChange = { comment = it },
                    label = { Text("Komentar") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(rating, comment)
                }
            ) {
                Text("Spremi")
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismiss() }) {
                Text("Odustani")
            }
        }
    )
}
