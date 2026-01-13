package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hr.foi.air.ws.models.Statistics
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.repository.StatisticsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StatisticsViewModel : ViewModel() {

    private val TAG = "Backend"

    private val repository =
        StatisticsRepository(NetworkService.statisticsService)

    // --- STATE ---
    private val _mostReviewed = MutableStateFlow<List<Statistics>>(emptyList())
    val mostReviewed: StateFlow<List<Statistics>> = _mostReviewed

    private val _bestRated = MutableStateFlow<List<Statistics>>(emptyList())
    val bestRated: StateFlow<List<Statistics>> = _bestRated

    private val _worstRated = MutableStateFlow<List<Statistics>>(emptyList())
    val worstRated: StateFlow<List<Statistics>> = _worstRated


    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // --- PUBLIC API ---
    fun loadMostReviewedMeals() {
        load(
            loader = { repository.getMostReviewedMeals() },
            onSuccess = { _mostReviewed.value = it }
        )
    }

    fun loadTopRatedMeals() {
        load(
            loader = { repository.getTopRatedMeals() },
            onSuccess = { _bestRated.value = it }
        )
    }

    fun loadWorstRatedMeals() {
        load(
            loader = { repository.getWorstRatedMeals() },
            onSuccess = { _worstRated.value = it }
        )
    }

    /*fun loadProblematicMeals() {
        Log.d("Backend", "Loading problematic meals")
        load(
            loader = { repository.getProblematicMeals() },
            onSuccess = { _problematicMeals.value = it }
        )
    }*/

    // --- CORE LOADER ---
    private fun load(
        loader: suspend () -> List<Statistics>,
        onSuccess: (List<Statistics>) -> Unit
    ) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                onSuccess(loader())
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }


    // --- PDF DOWNLOAD ---
    fun downloadPdf(
        from: String,
        to: String,
        onSuccess: (ByteArray) -> Unit
    ) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                Log.d("Backend", "Downloading PDF from $from to $to")

                val pdfBytes = repository.downloadStatisticsPdf(from, to)

                Log.d("Backend", "PDF downloaded successfully (${pdfBytes.size} bytes)")

                onSuccess(pdfBytes)

            } catch (e: Exception) {
                Log.e("Backend", "PDF download failed", e)
                _error.value = "Neuspješan download PDF-a"
            } finally {
                _loading.value = false
            }
        }
    }
}
