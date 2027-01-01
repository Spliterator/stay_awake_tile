package app.stayawaketile

import android.content.Intent

/** What ends it besides a tap: signs that the phone was put away, or can't afford a lit screen. */
val ENDS_ON = setOf(Intent.ACTION_SCREEN_OFF, Intent.ACTION_POWER_DISCONNECTED, Intent.ACTION_BATTERY_LOW)

fun endsOn(action: String?): Boolean = action in ENDS_ON
