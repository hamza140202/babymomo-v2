# Signing

Release APKs and AABs are signed with a key that is not in this repository.

| | |
| --- | --- |
| Alias | `babymomo` |
| Certificate DN | CN=BabyMomo, O=Ansari Bilal, L=Ahmedabad, ST=Gujarat, C=IN |
| Certificate SHA-256 | `060ed03792e2fdc678d9123be836eb340aa29ff15079be95bf7d8902f8cc388b` |
| Where the key lives | A private Google Drive folder owned by the project owner, copied into this repository's Actions secrets as `BABYMOMO_KEYSTORE_B64`, `BABYMOMO_STORE_PASSWORD`, `BABYMOMO_KEY_ALIAS`, `BABYMOMO_KEY_PASSWORD` |

## Which key signed which build

| Build | Tag | Workflow run | Certificate SHA-256 |
| --- | --- | --- | --- |
| 2.1.0 (versionCode 66) | `v2.1.0` | 48772270115 (build, sign, emulator), 48773820710 (publish) | `060ed03792e2fdc678d9123be836eb340aa29ff15079be95bf7d8902f8cc388b` |

Every build before that was signed with an earlier key whose keystore and password were committed to this public repository, in `android/app/babymomo_release.keystore` and `android/app/build.gradle.kts`. That key is public and must be treated as compromised. Its APK assets have been removed from the releases, and the key is still in this repository's git history, so it cannot be un-published.

## Building

The workflow runs on tags and on manual dispatch only, never on a push to main, and it publishes a release only from a tag. Flutter is pinned to 3.47.1 because the project's Gradle wrapper is 8.14 and newer Flutter releases require Gradle 9.

## Verify a download

```sh
apksigner verify --print-certs app-release.apk
```

The SHA-256 digest must match the fingerprint above. An APK signed with any other key is not ours.

## Installing over an older build

The signing key changed, so an APK signed with the new key will not install over an older build. Uninstall the old app first; its data goes with it unless it was exported.
