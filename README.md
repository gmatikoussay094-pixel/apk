# LINGUA QUEST — Android prototype v0.1.0

A first installable Android build of a no-login language-learning game.

## Included in this build
- Native Android app written in Kotlin.
- Academy entry points for English, French, Spanish, German, Italian, Japanese, Turkish and Arabic.
- Starter vocabulary lesson.
- Word puzzle.
- Local QuestBot multiple-choice challenge (not a live AI service).
- XP progression saved locally on the device.
- No account or server required.

## Build status
- GitHub Actions build: successful.
- APK artifact: `lingua-quest-debug-apk`.
- Build type: debug APK, automatically signed with the Android debug key.
- Application ID: `com.linguaquest.app`.
- Version: `0.1.0`.

## Download
Open the repository Actions tab, select the successful "Build Lingua Quest APK" run, and download the `lingua-quest-debug-apk` artifact. The artifact is retained for 14 days.

## Important scope
This is an early playable prototype, not the complete planned game. The current language lessons use starter content, the QuestBot is a local quiz rather than a connected AI model, and the open-world map, adaptive curriculum, full word-game system, additional language packs and production release signing remain future development work.

## Source
The Android source is in `app/src/main`. The build workflow is `.github/workflows/android-apk.yml`.
