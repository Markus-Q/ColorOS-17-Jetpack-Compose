# Compatibility: Android 8 and up

`minSdk` is 26 and stays there. A feature of the kit must work on API 26 or have a fallback that looks right there.

| Feature | Where it works | Below |
| --- | --- | --- |
| Blur of glass (`RenderEffect`) | API 31 | Flat color of the material over a black page (`GlassStyle.fallbackBackdrop`) |
| Predictive back that follows the finger | API 36 | The system sends the progress itself |
| Haptic events that use predefined `VibrationEffect`s | API 29 | No vibration for those events |
| Everything else (touch motion, overscroll, soft shadow, metaball, music progress, arc title, dialogs, menus) | API 26 | n/a |

## Rules for new effects

- No AGSL (`RuntimeShader`, API 33), no `RenderEffect` outside the glass code, no `Modifier.blur`, no `Modifier.shadow(ambientColor / spotColor)` for looks (those colors
  are API 28). Draw with `Canvas`, `Brush` (linear, radial, sweep), `Path` and layers instead.
- A soft shadow is layered outlines: `Modifier.softShadow`. A soft edge on a sweep gradient is a radial mask with `BlendMode.DstIn` on an offscreen layer (see `IrisMusicProgress`).
- `MetaballShape` is the zero line of a smoothly blended distance field, traced into a plain path: real metaball look (the bodies bulge towards each other, the neck thins and tears), no shader or render effect, so it works on every supported version.
- If a call needs a newer API, guard it with `Build.VERSION.SDK_INT` and make the older branch look intentional, not broken. Say so in the KDoc.
- Do not add a dependency just for an effect. The kit depends on Compose and AndroidX core only.

## Checking

There is no emulator in the cloud sessions. The build workflow (`.github/workflows/build-check.yml`) checks that everything compiles against `compileSdk 37` (the compiler
flags calls to APIs above the `minSdk` only where lint runs, so read your own code for them); it cannot show how anything looks. Name what you could not run.
