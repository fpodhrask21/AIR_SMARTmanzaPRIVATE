package hr.foi.air.smartmenza.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import hr.foi.air.smartmenza.context.SettingsDataStore
import hr.foi.air.smartmenza.helpers.NotificationHelper
import kotlinx.coroutines.flow.first

class CanteenNotificationsWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork() : Result {
        val enabled = SettingsDataStore
            .isCanteenNotificationsEnabled(applicationContext)
            .first()

        if (!enabled) {
            return Result.success()
        }

        val message = "Canteen notification data here"
        NotificationHelper.showCanteenNotification(applicationContext, message)
        return Result.success()
    }
}