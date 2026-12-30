# RTO Prep India

A **free, open-source, ad-free, analytics-free, 100% offline** Indian Driving Licence (RTO) Learner's Licence exam preparation app built with **Kotlin** and **Jetpack Compose**.

## Privacy First
- **Zero Ads** — no AdMob, no Meta Audience Network, no mediation SDKs.
- **Zero Analytics / Tracking** — no Firebase Analytics, no telemetry, no crash reporters.
- **Zero Internet Permission** — the app does not declare `android.permission.INTERNET`.
- **100% Local Storage** — bookmarks, language, theme, and exam history stay strictly on your device via Android DataStore.

## Features
- **350 Verified Bilingual Questions (English & Hindi)** grounded in MoRTH Rules of the Road Regulations, Motor Vehicles Act (1988, amended 2019), and CMVR.
- **108 Official IRC:67 Vector Road Signs** (42 Mandatory, 43 Cautionary, 23 Informatory) rendered natively via Jetpack Compose `Canvas` with zero raster bloat.
- **Question Bank** — search, filter by category, bookmark questions, and review explanations.
- **Practice Mode** — untimed interactive practice with instant color-coded feedback, explanations, and per-question answer persistence.
- **Timed Mock Exam** — official-style 15-question timed test (30 seconds per question, 9/15 to pass) with detailed scorecard and answer review.
- **RTO Codes & Driving Laws Guide** — searchable directory of all 36 Indian States & UTs RTO codes plus key Motor Vehicles Act rules and penalties.
- **Offline Progress & Exam History** — track past mock exam attempts, pass rate, accuracy, and best score locally.
- **High-Refresh-Rate & Light/Dark Mode** — adapts automatically to 90Hz/120Hz/144Hz displays with Material 3 theming (System / Light / Dark) and snappy animations.

## Performance (R8 Benchmark Build)
Tested on a Nothing Phone (`A059P`, 90 Hz active / 120 Hz capable):
- **APK Size:** `1.41 MB` (R8-minified & resource-shrunk)
- **Cold Launch:** `249 ms`
- **Janky Frames (fast scroll across 108 signs + 350 questions):** `3.20%` (`1` missed vsync across `749` frames)

## Build Instructions
Requirements: JDK 21, Android SDK (`platforms/android-36`).

```bash
# Debug build
gradle assembleDebug

# R8-minified benchmark/test build (signed with debug key)
gradle assembleBenchmark

# Unsigned release build (configure your keystore to sign)
gradle assembleRelease
```

## Content Attribution
All questions, vector road sign illustrations, RTO code listings, and law summaries in this repository are originally authored from public-domain Indian traffic rules, IRC:67 standards, and the Motor Vehicles Act / Central Motor Vehicles Rules (CMVR) published by the Ministry of Road Transport and Highways (MoRTH). No proprietary databases or third-party app assets are included.

## License
Released under the [MIT License](LICENSE).
