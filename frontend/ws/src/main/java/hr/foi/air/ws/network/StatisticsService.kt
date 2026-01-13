package hr.foi.air.ws.network
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Statistics
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Streaming
import okhttp3.ResponseBody

interface StatisticsService {

    @GET("statistics/most-reviewed")
    suspend fun getMostReviewedMeals(): SuccessfulResponseBody<Statistics>

    @GET("statistics/top-rated")
    suspend fun getTopRatedMeals(): SuccessfulResponseBody<Statistics>

    @GET("statistics/worst-rated")
    suspend fun getWorstRatedMeals(): SuccessfulResponseBody<Statistics>

    @GET("statistics/problematic-meals")
    suspend fun getProblematicMeals(): SuccessfulResponseBody<Statistics>

    @GET("statistics/export/pdf") //?from=2024-12-12&to=2025-01-01
    @Streaming
    suspend fun downloadStatisticsPdf(
        @Query("from") from: String,
        @Query("to") to: String
    ): Response<ResponseBody> //MOŽDA KRIVI IMPORT KLASE RESPONSE BODY

}
