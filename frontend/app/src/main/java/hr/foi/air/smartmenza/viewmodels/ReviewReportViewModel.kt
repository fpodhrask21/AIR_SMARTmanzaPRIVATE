package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.repository.ReviewRepository
import hr.foi.air.ws.repository.ReportRepository
import kotlinx.coroutines.launch

class ReviewReportViewModel : ViewModel() {
    private val _reviews = MutableLiveData<List<Review>>(emptyList())
    val reviews: LiveData<List<Review>> = _reviews

    private val reviewRepository = ReviewRepository(NetworkService.reviewService)
    private val reportRepository = ReportRepository(NetworkService.reportService)

    // --- REVIEWS ---

    fun getReviews(mealId: Int, sortId: Int) {

        viewModelScope.launch {
            try {
                val data = reviewRepository.getReviews(mealId, sortId)
                _reviews.value = data
            } catch (e:Exception) {
                Log.e("Backend", "Error: ${e.message}")
                _reviews.value = emptyList()
            }
        }
    }

    fun createReview(body: ReviewCreate) {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Creating review...")
                reviewRepository.createReview(body)
                Log.d("Backend", "Review successfully created")
                getReviews(body.mealId, 0)
            } catch (e: Exception) {
                Log.e("Backend", "Error, unable to create review: ${e.message}")
            }
        }
    }
    fun updateReview(reviewId: Int, body: ReviewCreate) {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Updating review...")
                reviewRepository.updateReview(reviewId, body)
                Log.d("Backend", "Review successfully updated")

                getReviews(body.mealId, 0)
            } catch (e: Exception) {
                Log.e("Backend", "Error, unable to update review: ${e.message}")
            }
        }
    }
    fun deleteReview(mealId: Int?, userId: Int?) {
        if (mealId == null || userId == null) return

        viewModelScope.launch {
            try {
                Log.d("Backend", "Deleting review...")
                reviewRepository.deleteReview(mealId, userId)
                Log.d("Backend", "Review successfully deleted")

                getReviews(mealId, 0)

            } catch (e: Exception) {
                Log.e("Backend", "Unable to delete review: ${e.message}")
            }
        }
    }

    // --- REPORTS ---
    private val _reports = MutableLiveData<List<Report>>(emptyList())
    val reports: LiveData<List<Report>> = _reports

    private val _selectedReport = MutableLiveData<Report?>()
    val selectedReport: LiveData<Report?> = _selectedReport

    fun getReportsForReview(reviewId: Int) {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Loading reports for review $reviewId...")
                val data = reportRepository.getReportsForReview(reviewId)
                _reports.value = data
                Log.d("Backend", "Reports loaded: ${data.size}")
            } catch (e: Exception) {
                Log.e("Backend", "Unable to load reports: ${e.message}")
                _reports.value = emptyList()
            }
        }
    }

    fun getReportById(reportId: Int) {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Loading report $reportId...")
                val report = reportRepository.getReportById(reportId)
                _selectedReport.value = report
                Log.d("Backend", "Report loaded: $report")
            } catch (e: Exception) {
                Log.e("Backend", "Unable to load report: ${e.message}")
                _selectedReport.value = null
            }
        }
    }

    fun getPendingReports() {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Loading pending reports...")
                val data = reportRepository.getPendingReports()
                _reports.value = data
                Log.d("Backend", "Pending reports loaded: ${data.size}")
            } catch (e: Exception) {
                Log.e("Backend", "Unable to load pending reports: ${e.message}")
                _reports.value = emptyList()
            }
        }
    }

    fun createReport(body: CreateReport) {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Creating report...")
                reportRepository.createReport(body)
                Log.d("Backend", "Report successfully created")
                getPendingReports()
            } catch (e: Exception) {
                Log.e("Backend", "Unable to create report: ${e.message}")
            }
        }
    }

    fun rejectReport(reportId: Int) {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Rejecting report $reportId...")
                reportRepository.rejectReport(reportId)
                Log.d("Backend", "Report successfully rejected")
                getPendingReports()
            } catch (e: Exception) {
                Log.e("Backend", "Unable to reject report: ${e.message}")
            }
        }
    }

    fun resolveReport(reportId: Int) {
        viewModelScope.launch {
            try {
                Log.d("Backend", "Resolving report $reportId...")
                reportRepository.resolveReport(reportId)
                Log.d("Backend", "Report successfully resolved")
                getPendingReports()
            } catch (e: Exception) {
                Log.e("Backend", "Unable to resolve report: ${e.message}")
            }
        }
    }
}