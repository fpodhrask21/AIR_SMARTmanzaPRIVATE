package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate
import hr.foi.air.ws.request_handlers.ReviewHandlers.PostReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.GetReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.PutReviewRequestHandler

class ReviewsViewModel : ViewModel() {
    private val _reviews = MutableLiveData<List<Review>>(emptyList())
    val reviews: LiveData<List<Review>> = _reviews

    fun loadReviews(mealId: Int) {
        val handler = GetReviewRequestHandler(mealId)

        handler.sendRequest(object : ResponseListener<Review> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Review>) {
                _reviews.value = response.data.toList()
                Log.d("Backend", "Reviews: ${_reviews.value}")
            }
            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "Network failure: ${t.message}")
            }
            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "Backend error: ${response.message}")
            }
        })
    }

    fun createReview(body: ReviewCreate) {
        val handler = PostReviewRequestHandler(body)

        handler.sendRequest(object : ResponseListener<Review> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Review>) {
                Log.d("Backend", "Succesful response")
                loadReviews(body.mealId)
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.d("Backend", "Error response")
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.d("Backend", "Network error response")
            }
        })
    }

    fun updateReview(mealId: Int, body: ReviewCreate) {
        val handler = PutReviewRequestHandler(mealId, body)

        handler.sendRequest(object : ResponseListener<Review> {

            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Review>) {
                Log.d("Backend", "Succesful response")
                loadReviews(body.mealId)
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.d("Backend", "Error response")
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.d("Backend", "Network error response")
            }
        })
    }
}