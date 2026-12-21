# MiniAiLive Liveness

Android app built on the MiniAiLive face SDK (`libs/miniailive.aar`).

- Application ID: `com.miniai.face.liveness`
- Features (set in `app/src/main/java/com/miniai/recognition/test/Product.kt`):
  - Liveness Detection: live camera only; averages consecutive frames and compares with the liveness score.
- Settings:
  - Liveness score (default 0.70)
  - Frames per check (default 10)
  - License status and device code

## License

`BuiltInLicense.KEY` holds the MAI1. key. It must be issued for this app's application ID
(`com.miniai.face.liveness`). If your key was issued for another ID, either issue a new key or change
`applicationId` in `app/build.gradle` to the ID the key was issued for.

## Build

```
gradlew.bat clean assembleRelease
```

The APK is `app/build/outputs/apk/release/app-release.apk`. It is signed with the local debug key so it
installs directly; use your own release key for Google Play.

## Branding

- Launcher icon: `res/mipmap-*` (MiniAiLive logo). Header logo: `res/drawable-nodpi/ic_logo.png`.
- Hero image: replace `res/drawable/hero_image.xml` with `res/drawable-nodpi/hero_image.png` (1080 x 624).
- Card icons: `res/drawable/ic_feature_*.xml`.
- Colors: `res/values/colors.xml`. Text: `res/values/strings.xml`.
