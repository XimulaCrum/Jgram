# Jgram for Android

![Jgram Logo](.github/Jgram.png)

## Overview

**Jgram** is a privacy-hardened Android Telegram fork based on **AyuGram4A**, with selected UI and workflow improvements for power users.

This fork currently focuses on:

- Jgram launcher branding with switchable launcher name/icon presets
- `duress password` support
- selective account logout on duress trigger
- biometric unlock on top of the existing app lock flow
- Korean localization cleanup for Ayu/extera settings

## Highlights

- Launcher presets: `좆까라그램`, `Jgram`, `Wallet`, `Debug`
- Custom launcher icon presets from the in-app appearance settings
- Duress password that logs out selected accounts and restarts the app
- Existing AyuGram core features retained

## Build

1. Clone this repository.
2. Prepare `API_KEYS`.
3. Add your signing key to `TMessagesProj/config/extera.jks`.
4. Build with Gradle:

```bash
./gradlew assembleAfatRelease
```

Debug builds can coexist with the original AyuGram install by using the debug flavor.

## Release Artifact

Current local debug artifact example:

`TMessagesProj/build/outputs/apk/beta/debug/jgram-beta-universal-14032026.apk`

## Credits

- [AyuGram4A](https://github.com/AyuGram/AyuGram4A)
- [exteraGram](https://github.com/exteraSquad/exteraGram)
- [Telegraher](https://github.com/nikitasius/Telegraher)
- [Cherrygram](https://github.com/arsLan4k1390/Cherrygram)
- [Nagram](https://github.com/NextAlone/Nagram)
