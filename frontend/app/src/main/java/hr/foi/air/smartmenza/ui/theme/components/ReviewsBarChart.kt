package hr.foi.air.smartmenza.ui.theme.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import hr.foi.air.ws.models.Statistics
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

@Composable
fun ReviewsBarChart(statistics: List<Statistics>) {

    //broj recenzija po jelu
    AndroidView(
        factory = { context ->
            BarChart(context).apply {
                description.isEnabled = false
                axisRight.isEnabled = false
                setFitBars(true)
                legend.isEnabled = true
            }
        },
        update = { chart ->
            val entries = statistics.mapIndexed { index, item ->
                BarEntry(index.toFloat(), item.totalReviews?.toFloat() ?: 0.toFloat())
            }

            val dataSet = BarDataSet(entries, "Broj recenzija").apply {
                valueTextSize = 12f
            }

            val data = BarData(dataSet)
            chart.data = data

            chart.xAxis.apply {
                valueFormatter = IndexAxisValueFormatter(statistics.map { it.mealName })
                granularity = 1f
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                labelRotationAngle = -30f
            }

            chart.invalidate()
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    )
}
