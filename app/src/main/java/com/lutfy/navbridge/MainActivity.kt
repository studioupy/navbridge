package com.lutfy.navbridge

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createChannelIfNeeded()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    10
                )
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
        }

        val infoText = TextView(this).apply {
            text = "1. Beri izin Akses Notifikasi untuk NavBridge.\n" +
                   "2. Buka Mi Fitness > Perangkat > Notifikasi Aplikasi, centang NavBridge (matikan Google Maps agar tidak ganda).\n" +
                   "3. Kunci NavBridge dan Mi Fitness di Recent Apps ColorOS."
            textSize = 15f
            setPadding(0, 0, 0, 32)
        }

        val btnPermission = Button(this).apply {
            text = "Buka Izin Akses Notifikasi"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        }

        val btnTest = Button(this).apply {
            text = "Tes Kirim Arah ke Jam"
            setOnClickListener {
                val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                val notif = NotificationCompat.Builder(this@MainActivity, "navbridge_watch_channel")
                    .setSmallIcon(android.R.drawable.ic_dialog_map)
                    .setContentTitle("Navigasi")
                    .setContentText("200 m -> Belok kiri ke Jl. Jenderal Soedirman")
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .build()
                manager.notify(102, notif)
            }
        }

        layout.addView(infoText)
        layout.addView(btnPermission)
        layout.addView(btnTest)
        setContentView(layout)
    }

    private fun createChannelIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "navbridge_watch_channel",
                "NavBridge ke Smartwatch",
                NotificationManager.IMPORTANCE_HIGH
            )
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }
}
