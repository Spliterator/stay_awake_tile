# stay_awake_tile

Small sibling of `../bedtime_tile` (same build setup; its CLAUDE.md has the adb tips for tiles). See `README.md` for use.

- **Why not Android's own "Stay awake" developer option:** a work profile can cap the screen timeout, and
  Android ignores that option while such a cap is set (`dumpsys power`: `mStayOn=false`).
- **Why a window and not a wake lock:** ColorOS kills any app that holds a screen wake lock while another app is in front
  (`WakeLockCheck`, then `kill by guardelf` in logcat, about 31 s after the last touch with a 15 s timeout). Showing the
  notification or a battery exemption doesn't help. A window with `FLAG_KEEP_SCREEN_ON` is left alone (checked 2027-01-01).
- **Permissions can't be granted over adb** on this phone (`pm grant` and `appops set` are refused), so open the settings page instead.
- **Trying it over adb:** `cmd statusbar expand-settings`, then `cmd statusbar click-tile app.stayawaketile/.StayAwakeTile`.
  `dumpsys activity services app.stayawaketile` shows if it is on.
- **Build:** set `JAVA_HOME` to a JDK 21.
