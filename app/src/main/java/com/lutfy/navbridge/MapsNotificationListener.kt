package com.lutfy.navbridge

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.core.app.NotificationCompat

class MapsNotificationListener : NotificationListenerService() {

    private val channelId = "navbridge_watch_channel"
    private var lastSentText = ""

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val packageName = sbn?.packageName ?: return
        if (packageName != "com.google.android.apps.maps") return

        val extras = sbn.notification?.extras ?: return
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()?.trim().orEmpty()
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()?.trim().orEmpty()

        if (title.isEmpty() && text.isEmpty()) return

        val formattedDirection = formatForWatch(title, text)
        if (formattedDirection == lastSentText) return
        lastSentText = formattedDirection

        pushWatchNotification(formattedDirection)
    }

    private fun formatForWatch(distanceOrStep: String, streetInfo: String): String {
        val combined = if (streetInfo.isNotEmpty()) {
            "$distanceOrStep -> $streetInfo"
        } else {
            distanceOrStep
        }
        return combined.replace(Regex("[^\\p{L}\\p{N}\\p{P}\\p{Z}>-]"), "").take(110)
    }

    private fun pushWatchNotification(message: String) {
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_map)
            .setContentTitle("Navigasi")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOnlyAlertOnce(false)
            .setAutoCancel(true)
            .build()

        manager.notify(101, notification)
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "NavBridge ke Smartwatch",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Meneruskan instruksi arah Google Maps ke Mi Fitness"
            }
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }
}
