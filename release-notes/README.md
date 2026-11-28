# KirinList Release Notes

Each KirinList Android version has its own curated release note file. Published GitHub Releases use stable numeric version tags only; debug builds are kept separate as temporary Actions artifacts.

Examples:

```text
1.7.1 -> release-notes/v1.7.1.md
1.7.2 -> release-notes/v1.7.2.md
1.8.0 -> release-notes/v1.8.0.md
```

The current application versions are defined in the root `version.kt` file:

- `AppVersion.NAME` and `AppVersion.CODE` for Android phone / tablet.
- `AppVersion.WEAR_NAME` and `AppVersion.WEAR_CODE` for Wear OS.

Before changing the version in `version.kt`, create or update the matching `release-notes/vX.Y.Z.md` file.

The Android release workflow reads the version from `version.kt`, checks that the matching release note exists, and uses that file as the GitHub Release description. If the note is missing, empty, or has a mismatched heading, publishing stops.

Editing a release note after publication runs the **Sync KirinList Release Notes** workflow. It updates the existing GitHub Release description without rebuilding, resigning, or replacing the APK.
