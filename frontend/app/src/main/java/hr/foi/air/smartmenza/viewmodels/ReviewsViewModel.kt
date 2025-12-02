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
import hr.foi.air.ws.request_handlers.ReviewHandlers.DeleteReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.PostReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.GetReviewRequestHandler
import hr.foi.air.ws.request_handlers.ReviewHandlers.PutReviewRequestHandler

class ReviewsViewModel : ViewModel() {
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

}