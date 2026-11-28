# KirinList

An unofficial Android client for [AniList](https://anilist.co), forked from [AniHyou](https://github.com/axiel7/AniHyou-android).

[![Download APK](https://img.shields.io/badge/Download-APK-536DFE?style=for-the-badge&logo=android&logoColor=white)](https://github.com/lanzmagick/KirinList/releases)
[![Fork](https://img.shields.io/github/forks/lanzmagick/KirinList?style=for-the-badge&logo=github&label=Fork)](https://github.com/lanzmagick/KirinList/fork)
[![License](https://img.shields.io/badge/License-GPL--3.0-blue.svg?style=for-the-badge)](LICENSE)

Track your anime and manga, discover new titles, and manage your AniList lists. An AniList account is required for account features.

<details>
<summary><strong>Features</strong></summary>

- Anime and manga lists with progress tracking.
- Search, discovery, recommendations, and an airing calendar.
- Profiles, activity feeds, reviews, and notifications.
- Home screen widgets and a Wear OS companion app.

</details>

<details>
<summary><strong>Downloads</strong></summary>

KirinList signed stable APKs are published on this fork's [Releases page](https://github.com/lanzmagick/KirinList/releases). Downloadable APKs use the KirinList filename and production release signing; debug APK artifacts are no longer published.

</details>

<details>
<summary><strong>Build</strong></summary>

Open the project in Android Studio with JDK 17 and the required Android SDK. To compile an unsigned FOSS release build for local verification:

```sh
./gradlew :app:assembleFossRelease --no-daemon
```

Signed, distributable release APKs are built and published through the stable-release workflow using the repository's Android signing key.

</details>

<details>
<summary><strong>Credits and license</strong></summary>

KirinList is based on [AniHyou for Android](https://github.com/axiel7/AniHyou-android) by [axiel7](https://github.com/axiel7) and its contributors. Original contributor and translation credits are retained in the app.

The project is distributed under the [GNU General Public License v3.0](LICENSE). Original copyright notices and source attribution are retained.

</details>
