package hr.foi.air.ws.repository.interfaces

import hr.foi.air.ws.models.Review
import hr.foi.air.ws.models.ReviewCreate

interface IReviewRepository {

    suspend fun getReviews(mealId: Int, sortId: Int): List<Review>

    suspend fun createReview(body: ReviewCreate)

    suspend fun updateReview(reviewId: Int, body: ReviewCreate)

    suspend fun deleteReview(mealId: Int, userId: Int)
}
