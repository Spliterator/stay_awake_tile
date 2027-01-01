# Changelog

All notable changes. The format is [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and versions follow
[Semantic Versioning](https://semver.org/).

To release: raise `versionCode` and `versionName` in `app/build.gradle.kts`, move the notes from Unreleased to the new version,
run the tests, build with `gradlew assembleRelease`, install and try it on the phone, commit, tag `vX.Y.Z`.

## [Unreleased]

### Added

- MIT license, and instructions for installing the APK.

## [0.1.1] - 2027-01-01

### Fixed

- The setup page has margins again.

## [0.1.0] - 2027-01-01

### Added

- A Stay awake tile that keeps the screen on until you tap it again, unplug the phone, turn the screen off, or the battery
  runs low.
