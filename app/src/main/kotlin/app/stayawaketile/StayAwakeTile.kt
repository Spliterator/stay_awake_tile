package app.stayawaketile

import android.app.PendingIntent
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class StayAwakeTile : TileService() {
    override fun onStartListening() {
        listening = this
        draw()
    }

    override fun onStopListening() {
        listening = null
    }

    /** The service redraws the tile once it has really started or stopped. */
    override fun onClick() {
        if (!Settings.canDrawOverlays(this)) {
            val open = Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivityAndCollapse(PendingIntent.getActivity(this, 0, open, PendingIntent.FLAG_IMMUTABLE))
            return
        }
        val service = Intent(this, StayAwakeService::class.java)
        if (StayAwakeService.isOn) stopService(service) else startForegroundService(service)
    }

    private fun draw() {
        val tile = qsTile ?: return
        tile.state = if (StayAwakeService.isOn) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.subtitle = when {
            !Settings.canDrawOverlays(this) -> "Tap to set up"
            StayAwakeService.isOn -> "On"
            else -> "Off"
        }
        tile.updateTile()
    }

    companion object {
        @Volatile private var listening: StayAwakeTile? = null

        /** Redraws the tile if the panel is open. When it is closed, opening it draws the tile anyway. */
        fun refresh() {
            Handler(Looper.getMainLooper()).post { listening?.draw() }
        }
    }
}
