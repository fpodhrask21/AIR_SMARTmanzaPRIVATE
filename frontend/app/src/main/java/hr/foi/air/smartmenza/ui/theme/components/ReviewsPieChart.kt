package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import hr.foi.air.ws.models.Statistics

@Composable
fun ReviewsPieChart(statistics: List<Statistics>) {

    //udio recenzija
    AndroidView(
        factory = { context ->
            PieChart(context).apply {
                description.isEnabled = false
                isDrawHoleEnabled = true
                setEntryLabelTextSize(12f)
                legend.isEnabled = true
            }
        },
        update = { chart ->
            val entries = statistics.map {
                PieEntry(it.totalReviews?.toFloat() ?: 0.toFloat(), it.mealName)
            }

            val dataSet = PieDataSet(entries, "Udio recenzija").apply {
                sliceSpace = 3f
                valueTextSize = 12f
                setColors(ColorTemplate.MATERIAL_COLORS.toList())
            }

            chart.data = PieData(dataSet)
            chart.invalidate()
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    )
}
