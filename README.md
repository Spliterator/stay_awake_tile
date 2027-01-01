# Stay Awake Tile

A quick settings tile that keeps the screen on, for work on phone apps over USB. Needs Android 14 or later.

- **Tap on:** the screen stays on, whatever the screen timeout is.
- **Tap off:** the normal timeout applies again. Unplugging, turning the screen off, or a low battery also ends it.

Open the app, allow notifications (that is how you see it is on), turn on **Display over other apps**, then tap **Add the tile**.
The screen is kept on by an empty window of one pixel. The app has no internet permission.

## Building

Needs JDK 21 and the Android SDK (platform 37.2), with `sdk.dir` in `local.properties`.

- `gradlew testDebugUnitTest` runs the tests.
- `gradlew assembleRelease` builds the app, signed with this PC's debug key.
