# stay_awake_tile

Small sibling of `../bedtime_tile` (same build setup; its CLAUDE.md has the adb tips for tiles). See `README.md` for use.

- **Why not Android's own "Stay awake" developer option:** a work profile can cap the screen timeout, and
  Android ignores that option while such a cap is set (`dumpsys power`: `mStayOn=false`). A screen wake lock isn't affected.
- **Trying it over adb:** `cmd statusbar expand-settings`, then `cmd statusbar click-tile app.stayawaketile/.StayAwakeTile`.
  `dumpsys power | grep stayawaketile` shows the lock.
- **Build:** set `JAVA_HOME` to a JDK 21.
