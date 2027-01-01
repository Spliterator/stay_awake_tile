package app.stayawaketile

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.os.PowerManager

/** Holds the screen on for as long as it runs. */
class StayAwakeService : Service() {
    private var lock: PowerManager.WakeLock? = null

    private val ender = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (endsOn(intent.action)) stopSelf()
        }
    }

    override fun onBind(intent: Intent?) = null

    override fun onCreate() {
        super.onCreate()
        getSystemService(NotificationManager::class.java).createNotificationChannel(
            NotificationChannel("on", getString(R.string.tile_name), NotificationManager.IMPORTANCE_LOW),
        )
        val notification = Notification.Builder(this, "on")
            .setSmallIcon(R.drawable.ic_sun)
            .setContentTitle("The screen is staying on")
            .build()
        startForeground(1, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        // Deprecated in favour of a window flag, but that only works while the app's own window is showing.
        @Suppress("DEPRECATION")
        lock = getSystemService(PowerManager::class.java)
            .newWakeLock(PowerManager.SCREEN_BRIGHT_WAKE_LOCK, "stayawaketile:screen")
            .apply { acquire() }
        registerReceiver(ender, IntentFilter().apply { ENDS_ON.forEach(::addAction) }, RECEIVER_NOT_EXPORTED)
        isOn = true
        StayAwakeTile.refresh()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int) = START_NOT_STICKY

    override fun onDestroy() {
        isOn = false
        unregisterReceiver(ender)
        lock?.release()
        StayAwakeTile.refresh()
        super.onDestroy()
    }

    companion object {
        /** The service and the tile share a process, so if that dies both are off. */
        @Volatile var isOn = false
            private set
    }
}
