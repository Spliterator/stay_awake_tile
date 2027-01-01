package app.stayawaketile

import android.Manifest
import android.app.Activity
import android.app.StatusBarManager
import android.content.ComponentName
import android.content.Intent
import android.graphics.drawable.Icon
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView

/** Only explains the tile and adds it. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 0)
        val pad = (24 * resources.displayMetrics.density).toInt()
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            addView(text("Tap the Stay awake tile to keep the screen on. Tap it again to stop."))
            addView(text("It also stops when you unplug the phone, turn the screen off, or the battery runs low."))
            addView(text("It keeps the screen on with an empty window of one pixel, so it must be allowed to display over other apps."))
            addView(button("Display over other apps") {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            })
            addView(button("Add the tile") { addTile() })
            addView(text("Version " + packageManager.getPackageInfo(packageName, 0).versionName))
        }
        // This setting replaces a view's own padding, so it can't be on the page itself.
        setContentView(FrameLayout(this).apply {
            fitsSystemWindows = true
            addView(page)
        })
    }

    private fun addTile() = getSystemService(StatusBarManager::class.java).requestAddTileService(
        ComponentName(this, StayAwakeTile::class.java), getString(R.string.tile_name),
        Icon.createWithResource(this, R.drawable.ic_sun), mainExecutor,
    ) {}

    private fun button(words: String, tap: () -> Unit) = Button(this).apply {
        text = words
        isAllCaps = false
        setOnClickListener { tap() }
    }

    private fun text(words: String) = TextView(this).apply {
        text = words
        textSize = 16f
        setPadding(0, 32, 0, 8)
    }
}
