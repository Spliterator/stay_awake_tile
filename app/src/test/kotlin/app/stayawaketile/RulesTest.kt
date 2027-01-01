package app.stayawaketile

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// Action names as Android documents them, not taken from the code.
class RulesTest {
    @Test fun `turning the screen off ends it`() = assertTrue(endsOn("android.intent.action.SCREEN_OFF"))

    @Test fun `unplugging ends it`() = assertTrue(endsOn("android.intent.action.ACTION_POWER_DISCONNECTED"))

    @Test fun `a low battery ends it`() = assertTrue(endsOn("android.intent.action.BATTERY_LOW"))

    @Test fun `plugging in or an unnamed event doesn't`() {
        assertFalse(endsOn("android.intent.action.ACTION_POWER_CONNECTED"))
        assertFalse(endsOn(null))
    }
}
