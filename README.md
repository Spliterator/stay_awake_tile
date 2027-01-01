# Stay Awake Tile

A quick settings tile that keeps the screen on, for work on phone apps over USB. Needs Android 14 or later.

- **Tap on:** the screen stays on, whatever the screen timeout is.
- **Tap off:** the normal timeout applies again. Unplugging, turning the screen off, or a low battery also ends it.

Open the app, allow notifications (that is how you see it is on), turn on **Display over other apps**, then tap **Add the tile**.
The screen is kept on by an empty window of one pixel. The app has no internet permission.

## Installing

Download the APK from the [latest release](https://github.com/Spliterator/stay_awake_tile/releases/latest) on the phone and open it.
It is signed with a debug key, and Android asks you to allow installs from your browser or file app.

On a Samsung phone, Auto Blocker may refuse the install. Turn it off under Settings > Security and privacy > Auto Blocker,
install, then turn it back on.

Tried on a OnePlus 12 only. Samsung and other phones are untested.

## Building

Needs JDK 21 and the Android SDK (platform 37.2), with `sdk.dir` in `local.properties` or `ANDROID_HOME` set.

- `gradlew testDebugUnitTest` runs the tests.
- `gradlew assembleRelease` builds the app, signed with your PC's debug key.

## License

[MIT](LICENSE)
