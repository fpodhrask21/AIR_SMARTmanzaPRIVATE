package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Review
import hr.foi.air.ws.request_handlers.ReviewRequestHandler

class ReviewsViewModel : ViewModel() {
    private val _reviews = MutableLiveData<List<Review>>(emptyList())
    val reviews: LiveData<List<Review>> = _reviews

    init {

    }

    fun loadReviews(mealId: Int) {
        val reviewsRequestHandler = ReviewRequestHandler(mealId)

        reviewsRequestHandler.sendRequest(object : ResponseListener<Review> {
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

    fun createReview(review: Review) {
        //val reviewRequestHandler = ReviewRequestHandler(review)
        // TODO: implement POST request
    }
}