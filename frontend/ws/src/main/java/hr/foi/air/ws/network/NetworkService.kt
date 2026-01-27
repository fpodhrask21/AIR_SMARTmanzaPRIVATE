package hr.foi.air.ws.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkService {
    private const val BASE_URL = "http://10.0.2.2:5106/api/"

    private var instance: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(OkHttpClient.Builder().addInterceptor(HttpLoggingInterceptor().setLevel(
            HttpLoggingInterceptor.Level.BODY)).build())
        .build()

    val reviewService: ReviewService = instance.create(ReviewService::class.java)
    val menuService: MenuService = instance.create(MenuService::class.java)
    val reportService : ReportService = instance.create(ReportService::class.java)
    val mealService : MealService = instance.create(MealService::class.java)
    val statisticsService : StatisticsService = instance.create(StatisticsService::class.java)
    val favoriteService: FavoriteService = instance.create(FavoriteService::class.java)
    val recommendationService: RecommendationService = instance.create(RecommendationService::class.java)
    val nutritionalValueService: NutritionalValueService = instance.create(NutritionalValueService::class.java)
    val userService: UserService = instance.create(UserService::class.java)
    val adminService: AdminService = instance.create(AdminService::class.java)

    val userDataService: UserDataService = instance.create(UserDataService::class.java)
}