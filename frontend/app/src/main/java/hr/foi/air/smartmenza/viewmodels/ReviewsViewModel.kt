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
    private val _reviews = MutableLiveData<List<Review>>()

    val reviews: LiveData<List<Review>> = _reviews

    init {
        val reviewsRequestHandler = ReviewRequestHandler(1)

        reviewsRequestHandler.sendRequest(object : ResponseListener<Review> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<Review>) {
                _reviews.value = response.data.toList()
                Log.d("ReviewsViewModel", "Reviews: ${_reviews.value}")
            }
            override fun onNetworkFailure(t: Throwable) {

            }
            override fun onErrorResponse(response: ErrorResponseBody) {

            }
        })
    }
}