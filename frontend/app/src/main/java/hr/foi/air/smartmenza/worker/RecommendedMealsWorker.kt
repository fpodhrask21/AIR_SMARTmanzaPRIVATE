package hr.foi.air.smartmenza.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import hr.foi.air.smartmenza.context.SettingsDataStore
import hr.foi.air.smartmenza.helpers.NotificationHelper
import kotlinx.coroutines.flow.first

class RecommendedMealsWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork() : Result {
        val enabled = SettingsDataStore
            .isRecommendedMealsEnabled(applicationContext)
            .first()

        if (!enabled) {
            return Result.success()
        }

        NotificationHelper.showRecommendedMealsNotification(applicationContext)
        return Result.success()
    }
}