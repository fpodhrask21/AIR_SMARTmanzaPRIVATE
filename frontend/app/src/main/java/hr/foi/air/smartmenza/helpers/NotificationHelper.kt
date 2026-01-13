package hr.foi.air.smartmenza.helpers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import hr.foi.air.smartmenza.R

object NotificationHelper {

    private const val DAILY_MENU_CHANNEL_ID = "daily_menu_channel"
    private const val RECOMMENDED_MEALS_CHANNEL_ID = "recommended_meals_channel"
    private const val CANTEEN_CHANNEL_ID = "canteen_notifications_channel"
    private const val SPECIAL_OFFERS_CHANNEL_ID = "special_offers_channel"

    fun showDailyMenuNotification(context: Context, dailyMenu: String) {
        createChannel(
            context,
            DAILY_MENU_CHANNEL_ID,
            "Dnevni meni",
            NotificationManager.IMPORTANCE_DEFAULT
        )

        val notification = NotificationCompat.Builder(context, DAILY_MENU_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Dnevni meni")
            .setContentText(dailyMenu)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(1001, notification)
    }

    fun showRecommendedMealsNotification(context: Context) {
        createChannel(
            context,
            RECOMMENDED_MEALS_CHANNEL_ID,
            "Preporučena jela",
            NotificationManager.IMPORTANCE_DEFAULT
        )

        val notification = NotificationCompat.Builder(context, RECOMMENDED_MEALS_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Preporučena jela")
            .setContentText("Imamo personalizirane preporuke jela za tebe!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(1002, notification)
    }

    fun showCanteenNotification(context: Context, message: String) {
        createChannel(
            context,
            CANTEEN_CHANNEL_ID,
            "Obavijesti o menzama",
            NotificationManager.IMPORTANCE_HIGH
        )

        val notification = NotificationCompat.Builder(context, CANTEEN_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Obavijest o menzi")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(1003, notification)
    }

    fun showSpecialOfferNotification(context: Context, offer: String) {
        createChannel(
            context,
            SPECIAL_OFFERS_CHANNEL_ID,
            "Posebne ponude",
            NotificationManager.IMPORTANCE_HIGH
        )

        val notification = NotificationCompat.Builder(context, SPECIAL_OFFERS_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Posebna ponuda! 🎉")
            .setContentText(offer)
            .setStyle(NotificationCompat.BigTextStyle().bigText(offer))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(1004, notification)
    }

    private fun createChannel(
        context: Context,
        channelId: String,
        channelName: String,
        importance: Int
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                channelName,
                importance
            )
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}