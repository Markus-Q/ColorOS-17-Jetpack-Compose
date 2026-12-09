---
name: iris-ui
description: Build or change Android Jetpack Compose screens with the Iris kit (ColorOS 17 look and feel, packages dev.irisui.*). Use it whenever a task touches an Iris screen or component, asks for a ColorOS-style settings page, list, dialog, bottom sheet, popup menu, large title, bottom pill, switch, slider, glass surface or overscroll, or edits a module named iris-*. It tells which Iris component to take, how a page is put together, and what must not be done (Material components, hard-coded colors, bounce on page open, APIs above Android 8).
---

# Building with Iris

Iris is a Jetpack Compose kit that looks and moves like ColorOS 17. Its modules are `iris-core`, `iris-effects`, `iris-navigation`,
`iris-buttons`, `iris-inputs`, `iris-content`, `iris-popups` and the umbrella `iris-ui`. Everything in it was measured on a device
and written for this kit; the values live in the code (KDoc) and in `docs/`, not in this file. This skill says how to work with it.

## Before you write anything

1. Find out what is there. The API reference is `docs/api/<module>.md` (generated from the source, always current), the visual
   tour is `docs/catalog.md`, and every component has a short working demo in `catalog/src/main/kotlin/dev/irisui/catalog/demos/`.
   Read the demo of the component you are about to use: it is the shortest correct example.
2. Check the app is set up (see `references/setup.md`): `IrisApp { }` at the root, `enableEdgeToEdge()` in the activity,
   `minSdk` 26.
3. Pick components from `references/components.md`. If the thing you need is not listed, search `docs/api/` before building it.

## Rules

**Components and tokens**
- Use Iris components, not Material ones. Do not mix `androidx.compose.material3` widgets into an Iris screen: they carry another
  shape language, other touch feedback and other colors. Text is `IrisText`, icons are `IrisIcon` (its `contentDescription`
  has no default: pass a string or `null` on purpose), lists are `IrisGroupedList` / `IrisListItem`.
- Colors, type, shapes and motion come from `IrisTheme.colors / typography / shapes / motion`. No hex values in screens. Most
  colors are translucent on purpose, so put text on the surface it was made for (`surface` on `background`,
  `surfaceElevated` on a sheet or dialog).
- Shapes: cards and fields are smooth squircles (`IrisTheme.shapes.*`), buttons, tabs and bars are `IrisTheme.shapes.pill`. Switches,
  sliders and progress bars are not squircles: leave their shapes alone.
- Spacing follows the screens in `catalog`: 16 dp page margin, section headers above groups of rows. Do not invent a
  new rhythm.

**Pages**
- A page is `IrisLargeTitleScaffold` (or `IrisScaffold` with `IrisTopBar`) around a `LazyColumn` that uses the `padding` it hands
  over as `contentPadding`; the first item is `LargeTitle()`. Content scrolls under the bars: never add your own top padding for them.
- Several screens go in an `IrisPageHost` with a `PageStack`. Opening a page must not bounce (the push spring is critically
  damped on purpose). Do not add your own enter animation on top.
- The bottom pill, FAB and toolbars float above the content. Reserve space through the scaffold's padding, not by shrinking the list.

**Touch and feel**
- Anything touchable that is not a list row gets `Modifier.touchMotion(...)` (the shrink-and-light-up press) or comes from a
  component that has it. Rows use `IrisListItem(onClick = ...)`.
- Haptics go through `LocalColorOSHaptics.current.perform(IrisHaptic.X)`. The stock apps are quiet: buttons, tabs and cards do
  not vibrate; toggles, steps of pickers and sliders and the edge of a list do. Do not add vibration to a plain tap.
- Lists get the ColorOS overscroll from `IrisApp`. Never put `overscroll(...)` of the system or a bounce animation of your own on a list.
- Popups are dialogs (`IrisDialog`, `IrisSingleChoiceDialog`, `IrisInputDialog`, `IrisLoadingDialog`), sheets (`IrisBottomSheet`)
  and menus (`IrisPopupMenuBox` with `IrisMenuItem`, `IrisMenuSubmenu`). They are drawn in the layer of `IrisApp` / `IrisPopupHost`,
  so they need that ancestor.

**Compatibility**
- The kit runs from Android 8 (API 26). New effects must work there without a shader (AGSL needs 33), `RenderEffect` (31) or any
  newer API. Where something genuinely needs a newer version (the blur of glass), write the fallback in the same change. See
  `references/compat.md`.

## Workflow

1. Plan the screen out of existing components (`references/screens.md` has the usual shapes).
2. Write it with theme tokens only. Keep state hoisted (`value` / `onValueChange`), like the kit does.
3. If you had to build a new reusable piece, put it in the module it belongs to (not in the app), give it KDoc that says what it is
   and what was measured, add a catalog demo and a `CatalogDestination` entry, then run `java tools/docs/DocGen.java` to refresh the docs.
4. Build. No Android SDK on the machine? Push the branch: `.github/workflows/build-check.yml` builds `:catalog:assembleDebug` and the log
   shows the compile errors (`grep "e: "`). Say plainly in the report what was built and what could only be read, not run.
5. Be honest about feel: spring constants, blur and haptics cannot be judged from code. Say what you changed and what must be tried on a phone.

## Pitfalls that cost time

- `IrisIcon(icon, null)` needs the second argument; forgetting it is a compile error, not a warning.
- Glass (`Modifier.glass`) blurs a `Backdrop`; inside the scaffolds it is provided. In a custom layout call `rememberBackdrop()`, mark the
  content with `backdropSource` and pass the backdrop in, or the glass has nothing to blur and falls back to a flat color.
- `LargeTitle()` only works as an item of the list whose `titleScrollOffset()` you pass to the scaffold.
- A shadow that must not darken a translucent surface: `Modifier.softShadow(shape)` keeps the area under the element free (`cutOut = true`).
- Do not copy code or assets from other ColorOS lookalike libraries. Write it for this kit; measure on a device if the value matters.

More: `references/setup.md`, `references/components.md`, `references/screens.md`, `references/feel.md`, `references/compat.md`.
