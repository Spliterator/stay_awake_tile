package app.stayawaketile

import android.Manifest
import android.app.Activity
import android.app.StatusBarManager
import android.content.ComponentName
import android.graphics.drawable.Icon
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/** Only explains the tile and adds it. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 0)
        val pad = (24 * resources.displayMetrics.density).toInt()
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            fitsSystemWindows = true
            setPadding(pad, pad, pad, pad)
            addView(text("Tap the Stay awake tile to keep the screen on. Tap it again to stop."))
            addView(text("It also stops when you unplug the phone, turn the screen off, or the battery runs low."))
            addView(Button(context).apply {
                text = "Add the tile"
                isAllCaps = false
                setOnClickListener { addTile() }
            })
            addView(text("Version " + packageManager.getPackageInfo(packageName, 0).versionName))
        })
    }

    private fun addTile() = getSystemService(StatusBarManager::class.java).requestAddTileService(
        ComponentName(this, StayAwakeTile::class.java), getString(R.string.tile_name),
        Icon.createWithResource(this, R.drawable.ic_sun), mainExecutor,
    ) {}

    private fun text(words: String) = TextView(this).apply {
        text = words
        textSize = 16f
        setPadding(0, 32, 0, 8)
    }
}
