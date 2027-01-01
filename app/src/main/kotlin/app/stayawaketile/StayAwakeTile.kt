package app.stayawaketile

import android.content.Intent
import android.os.Handler
import android.os.Looper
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
        val service = Intent(this, StayAwakeService::class.java)
        if (StayAwakeService.isOn) stopService(service) else startForegroundService(service)
    }

    private fun draw() {
        val tile = qsTile ?: return
        tile.state = if (StayAwakeService.isOn) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.subtitle = if (StayAwakeService.isOn) "On" else "Off"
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
