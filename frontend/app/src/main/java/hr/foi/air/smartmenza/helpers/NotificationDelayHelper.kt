package hr.foi.air.smartmenza.helpers

import java.time.Duration
import java.time.LocalDateTime
import java.util.Calendar

object NotificationDelayHelper {
    fun computeInitialDelay(hour: Int): Long {
        val now = LocalDateTime.now()
        var target = now.withHour(hour).withMinute(0)

        if (target.isBefore(now)) {
            target = target.plusDays(1)
        }

        return Duration.between(now, target).toMillis()
    }

    fun scheduleAtTenAm() : Long{
        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 10)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        // Ako je već prošlo 10:00 danas, zakazujemo za sutra
        if (target.before(now)) {
            target.add(Calendar.DAY_OF_MONTH, 1)
        }

        val initialDelay = target.timeInMillis - now.timeInMillis

        return initialDelay
    }
}
