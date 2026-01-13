package hr.foi.air.ws.repository

import hr.foi.air.ws.models.Statistics
import hr.foi.air.ws.network.StatisticsService
import hr.foi.air.ws.repository.interfaces.IStatisticsRepository

class StatisticsRepository(private val statisticsService: StatisticsService) : IStatisticsRepository {

    override suspend fun getMostReviewedMeals(): List<Statistics> {
        val response = statisticsService.getMostReviewedMeals()

        return response.data.toList()
    }

    override suspend fun getTopRatedMeals(): List<Statistics> {
        val response = statisticsService.getTopRatedMeals()

        return response.data.toList()

    }

    override suspend fun getWorstRatedMeals(): List<Statistics> {
        val response = statisticsService.getWorstRatedMeals()

        return response.data.toList()
    }

    override suspend fun getProblematicMeals(): List<Statistics> {
        val response = statisticsService.getProblematicMeals()

        return response.data.toList()
    }

    override suspend fun downloadStatisticsPdf(
        from: String,
        to: String
    ): ByteArray {

        val response = statisticsService.downloadStatisticsPdf(from, to)

        if (!response.isSuccessful) {
            throw Exception("PDF download failed: ${response.code()}")
        }

        val body = response.body()
            ?: throw Exception("PDF response body is null")

        return body.bytes()
    }
}