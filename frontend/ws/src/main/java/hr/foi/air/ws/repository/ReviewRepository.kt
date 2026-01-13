package hr.foi.air.ws.repository

import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate
import hr.foi.air.ws.network.ReviewService
import hr.foi.air.ws.repository.interfaces.IReviewRepository

class ReviewRepository(
    private val reviewService: ReviewService
) : IReviewRepository {

    override suspend fun getReviews(mealId: Int, sortId: Int): List<Review> {
        val response = if (sortId == 0) {
            reviewService.getReviews(mealId)
        } else {
            reviewService.getReviewsSorted(mealId, sortId)
        }

        return response.data.toList()
    }

    override suspend fun createReview(body: ReviewCreate) {
        reviewService.createReview(body)
    }

    override suspend fun updateReview(reviewId: Int, body: ReviewCreate) {
        reviewService.updateReview(reviewId, body)
    }

    override suspend fun deleteReview(mealId: Int, userId: Int) {
        reviewService.deleteReview(mealId, userId)
    }
}
