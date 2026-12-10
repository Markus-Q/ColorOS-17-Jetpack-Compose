# Setup

## Gradle

The modules are not on Maven. Copy the `iris-*` folders (or add the repository as a submodule), include them in
`settings.gradle.kts` and depend on the umbrella:

```kotlin
include(":iris-core", ":iris-effects", ":iris-navigation", ":iris-buttons", ":iris-inputs", ":iris-content", ":iris-popups", ":iris-ui")
```

```kotlin
dependencies { implementation(project(":iris-ui")) }
```

The modules share their build settings through the root `build.gradle.kts` (`subprojects { }` block: `compileSdk`, `minSdk 26`,
Java 17, Compose compiler plugin, Compose BOM) and `gradle/libs.versions.toml`. Take both along. Details: `docs/getting-started.md`.

Dependencies between modules: `iris-core` has none; everything else builds on `iris-core` and `iris-effects`; `iris-popups` also uses
`iris-buttons` and `iris-inputs`; `iris-ui` is the umbrella. A library module may only use modules it already depends on: check its `build.gradle.kts` before importing.

## Activity

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent { IrisApp { /* screens */ } }
    }
}
```

`IrisApp(darkTheme, colors, overscrollFactory) { }` provides theme, haptics, the popup layer and the ColorOS overscroll, and
sets the system bar icon colors. Without it dialogs, sheets and menus are composed in place instead of in their own layer.
`IrisTheme { }` alone gives only the tokens.

## Where things live

| Package | Contents |
| --- | --- |
| `dev.irisui.core` | `IrisTheme`, `IrisColors`, `IrisTypography`, `IrisShapes` (`SmoothRoundedCornerShape`, `SmoothPillShape`, `MetaballShape`), `IrisMotion`, `IrisIcons`, `IrisText`, `IrisIcon` |
| `dev.irisui.effects` | `glass` / `Backdrop`, `touchMotion`, `touchGlow`, `persistentGlow`, `softShadow`, `ReorderableColumn`, haptics, overscroll |
| `dev.irisui.navigation` | `IrisScaffold`, `IrisLargeTitleScaffold`, `IrisTopBar`, `IrisBottomNavPill`, `IrisSegmentedTabs`, `IrisPageHost` / `PageStack`, chips |
| `dev.irisui.buttons` | primary / secondary / text / icon buttons, `IrisRoundPlusButton`, `IrisFab` |
| `dev.irisui.inputs` | switch, slider, text fields, search bar, checkbox, radio, progress, `IrisMusicProgress`, `IrisMessageInputBar` |
| `dev.irisui.content` | `IrisCard`, `IrisListItem`, `IrisGroupedList`, `IrisSectionHeader`, badges, dividers |
| `dev.irisui.popups` | dialogs, `IrisBottomSheet`, popup menu, `IrisFloatingToolbar` |
