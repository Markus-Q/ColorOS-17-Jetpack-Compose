# Releasing the catalog app

The catalog APK is built by the **Release APK** workflow (`.github/workflows/release.yml`): run it from the Actions tab with the tag
(`v0.1.2-alpha`) or push a tag starting with `v`. It builds `:catalog:assembleRelease`, names the file `Iris-Catalog.apk`, takes the
notes from `.github/release-notes/<tag>.md` and attaches the APK to the release. Raise `versionCode` and `versionName` in
`catalog/build.gradle.kts` first: Android only installs a package over an older one when `versionCode` is higher.

## Signing

An APK can be updated in place only when it is signed with the same key as the installed one. The workflow signs with the project's
release key when these four repository secrets exist (Settings, Secrets and variables, Actions):

| Secret | Contents |
| --- | --- |
| `RELEASE_KEYSTORE_BASE64` | The keystore file, base64 on one line |
| `RELEASE_KEYSTORE_PASSWORD` | Password of the keystore |
| `RELEASE_KEY_ALIAS` | Alias of the key (`iris`) |
| `RELEASE_KEY_PASSWORD` | Password of the key (the same as the keystore's for a PKCS12 file; may be left out) |

Without them a local build is signed with the debug key so that it still installs, and an APK built that way cannot update one built with
the release key (or the other way round): uninstall first. For that reason the release workflow of this repository stops with an error
when the key is missing or cannot be read, and writes the SHA-256 fingerprint of the key it found into its log.

The log of the workflow says which one was used ("Signing with the release key.").

### Rules

* The keystore and its passwords are never committed (`*.jks` and `*.keystore` are in `.gitignore`) and never pasted into an issue, a
  pull request or a chat. Whoever has them can publish updates that Android accepts as yours.
* Keep a copy of the keystore file **and** its password outside of GitHub (a password manager). GitHub secrets cannot be read back. If the
  key is lost, no installed version can be updated any more: everybody has to uninstall.
* The public fingerprint of the certificate, to compare with an APK (`apksigner verify --print-certs Iris-Catalog.apk`):
  SHA-256 `F8:84:F5:8E:98:A0:F3:23:B6:6F:FF:27:CD:6C:82:3E:CD:49:3C:40:A5:A3:80:F9:19:BC:89:68:F9:AD:DE:2C`

### Making a new key

```
keytool -genkeypair -keystore iris-release.jks -storetype PKCS12 -alias iris -keyalg RSA -keysize 4096 -validity 10950
base64 -w0 iris-release.jks     # the value of RELEASE_KEYSTORE_BASE64
```

A new key means a one-time uninstall for everyone who has the app.
