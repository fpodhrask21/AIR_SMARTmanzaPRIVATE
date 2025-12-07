package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.CreateReport
import hr.foi.air.ws.models.Report
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate
import hr.foi.air.ws.request_handlers.ReportHandlers.GetReportByIdRequestHandler
import hr.foi.air.ws.request_handlers.ReportHandlers.GetReportPendingRequestHandler
import hr.foi.air.ws.request_handlers.ReportHandlers.GetReportsRequestHandler
import hr.foi.air.ws.request_handlers.ReportHandlers.PostReportRequestHandler
import hr.foi.air.ws.request_handlers.ReportHandlers.PutReportRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.DeleteReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.PostReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.GetReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.PutReviewRequestHandler

class ReviewReportViewModel : ViewModel() {
    private val _reviews = MutableLiveData<List<Review>>(emptyList())
    val reviews: LiveData<List<Review>> = _reviews

    fun getReviews(mealId: Int) {
        val handler = GetReviewRequestHandler(mealId)

        handler.sendRequest(object : ResponseListener<Review> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Review>) {
                _reviews.value = response.data.toList()
                Log.d("Backend", "Reviews loaded: ${_reviews.value}")
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Backend error while loading reviews: ${response.message}")
                _reviews.value = emptyList() // očisti ako nema rezultata ili error
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while loading reviews: ${t.message}")
            }
        })
    }
    fun createReview(body: ReviewCreate) {
        val handler = PostReviewRequestHandler(body)

        handler.sendRequest(object : ResponseListener<Review> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Review>) {
                Log.d("Backend", "Review successfully created")
                getReviews(body.mealId)
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to create review: ${response.message}")
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while creating review: ${t.message}")
            }
        })
    }
    fun updateReview(mealId: Int, body: ReviewCreate) {
        val handler = PutReviewRequestHandler(mealId, body)

        handler.sendRequest(object : ResponseListener<Review> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Review>) {
                Log.d("Backend", "Review successfully updated")
                getReviews(body.mealId)
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to update review: ${response.message}")
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while updating review: ${t.message}")
            }
        })
    }
    fun deleteReview(mealId: Int?, userId: Int?) {
        if (mealId == null || userId == null) return

        val handler = DeleteReviewRequestHandler(mealId, userId)

        handler.sendRequest(object : ResponseListener<Any> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Any>) {
                Log.d("Backend", "Review successfully deleted")
                getReviews(mealId)
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to delete review: ${response.message}")
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while deleting review: ${t.message}")
            }
        })
    }


    // ----------------------------
    // Reports
    // ----------------------------
    private val _reports = MutableLiveData<List<Report>>(emptyList())
    val reports: LiveData<List<Report>> = _reports

    private val _selectedReport = MutableLiveData<Report?>()
    val selectedReport: LiveData<Report?> = _selectedReport

    fun getReportsForReview(reviewId: Int) {
        val handler = GetReportsRequestHandler()
        handler.sendRequest(object : ResponseListener<Report> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Report>) {
                _reports.value = response.data.toList()
                Log.d("Backend", "Reports loaded: ${_reports.value}")
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to load reports: ${response.message}")
                _reports.value = emptyList()
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while loading reports: ${t.message}")
            }
        })
    }

    fun getReportById(reportId: Int) {
        val handler = GetReportByIdRequestHandler(reportId)
        handler.sendRequest(object : ResponseListener<Report> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Report>) {
                _selectedReport.value = response.data.firstOrNull()
                Log.d("Backend", "Report loaded: ${_selectedReport.value}")
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to load report: ${response.message}")
                _selectedReport.value = null
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while loading report: ${t.message}")
            }
        })
    }

    fun getPendingReports() {
        val handler = GetReportPendingRequestHandler()
        handler.sendRequest(object : ResponseListener<Report> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Report>) {
                _reports.value = response.data.toList()
                Log.d("Backend", "Pending reports loaded: ${_reports.value}")
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to load pending reports: ${response.message}")
                _reports.value = emptyList()
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while loading pending reports: ${t.message}")
            }
        })
    }

    fun createReport(body: CreateReport) {
        val handler = PostReportRequestHandler(body)
        handler.sendRequest(object : ResponseListener<Report> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Report>) {
                Log.d("Backend", "Report successfully created")
                getPendingReports()
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to create report: ${response.message}")
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while creating report: ${t.message}")
            }
        })
    }

    fun rejectReport(reportId: Int) {
        val handler = PutReportRequestHandler(reportId)
        handler.sendRequest(object : ResponseListener<Report> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Report>) {
                Log.d("Backend", "Report successfully rejected")
                getPendingReports()
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Unable to reject report: ${response.message}")
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure while rejecting report: ${t.message}")
            }
        })
    }

    fun resolveReport(reportId: Int) {
        val handler = PutReportRequestHandler(reportId)
        handler.sendRequest(object : ResponseListener<Report> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Report>) {
                Log.d("Backend", "Report successfully resolved")
                getPendingReports()
            }

            override fun onErrorResponse(response: ErrorResponseBody) { Log.e("Backend", "Unable to resolve report: ${response.message}") }
            override fun onNetworkFailure(t: Throwable) { Log.e("Backend", "Network failure while resolving report: ${t.message}") }
        })
    }

}