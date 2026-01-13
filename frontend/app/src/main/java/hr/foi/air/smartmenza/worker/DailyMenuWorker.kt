package hr.foi.air.smartmenza.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import hr.foi.air.smartmenza.context.SettingsDataStore
import hr.foi.air.smartmenza.helpers.NotificationHelper
import kotlinx.coroutines.flow.first

class DailyMenuWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork() : Result {
        val enabled = SettingsDataStore
            .isDailyMenuEnabled(applicationContext)
            .first()

        if (!enabled) {
            return Result.success()
        }

        val dailyMenu = fetchDailyMenu()

        NotificationHelper.showDailyMenuNotification(applicationContext, dailyMenu)
        return Result.success()
    }

    private fun fetchDailyMenu() : String {
        return "Daily menu data here"
    }
}