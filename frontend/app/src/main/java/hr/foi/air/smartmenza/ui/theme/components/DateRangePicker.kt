package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun DateRangePicker(
    from: String,
    to: String,
    onFromChange: () -> Unit,
    onToChange: () -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Button(onClick = onFromChange) {
            Text("Od: $from")
        }
        Button(onClick = onToChange) {
            Text("Do: $to")
        }
    }
}
