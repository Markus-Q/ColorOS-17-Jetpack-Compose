# Contributing

Thanks for helping with Iris. Bug reports, ideas and pull requests are all welcome.

## Report a bug or ask for a feature

Open an [issue](../../issues/new/choose) and pick a template. For a visual or motion difference to ColorOS, a screen
recording of both (the real app and the catalog app) helps most. Remove personal content first.

## Build

You need JDK 17 or newer (the one bundled with Android Studio works) and Android SDK platform 37.

```bash
./gradlew :catalog:assembleDebug
```

`./gradlew :catalog:installDebug` installs the catalog app on a connected phone. If a release APK of the catalog is
already installed, uninstall it first: it is signed with a different key. More in
[Getting started](docs/getting-started.md).

## Pull requests

1. Fork the repository and create a branch.
2. Keep one pull request to one change.
3. Make sure `./gradlew :catalog:assembleDebug` succeeds.
4. Try the change in the catalog app, in the dark and in the light theme (`--ez light true`).
5. If you changed a public API or its documentation comment, run `bash tools/docs.sh` to regenerate `docs/api/`.
6. For a visual change, add a screenshot or a short recording to the pull request.

## Rules for code and assets

* No fonts, icons, images, code or other assets taken from OPPO, OnePlus or ColorOS. The kit imitates the look with its
  own code.
* Code from other projects only if its license allows it, and say where it comes from in the pull request.
* Follow the style of the surrounding code. Public declarations get a KDoc comment.
* Never commit keys, passwords or private screen content.

By contributing you agree that your contribution is licensed under the [Apache License 2.0](LICENSE).
