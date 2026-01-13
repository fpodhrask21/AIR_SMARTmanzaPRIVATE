package hr.foi.air.ws.repository.interfaces

import hr.foi.air.ws.models.Statistics

interface IStatisticsRepository {

    suspend fun getMostReviewedMeals(): List<Statistics>

    suspend fun getTopRatedMeals(): List<Statistics>

    suspend fun getWorstRatedMeals(): List<Statistics>

    suspend fun getProblematicMeals(): List<Statistics>

    suspend fun downloadStatisticsPdf(from: String, to: String): ByteArray
}