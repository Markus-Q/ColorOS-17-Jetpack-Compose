# Feel: touch, motion, haptics, scrolling

These are the parts of Iris that cannot be judged from code. Change them only with a reason, and say in your report that they were not tried on a phone.

## Touch

- `Modifier.touchMotion` is the press of ColorOS 17: the element shrinks a little (large ones barely), gets lighter, and follows a dragging
  finger with a rubber band. Buttons, chips, tabs and icon buttons already have it; add it to custom touchable elements only.
- A card is not a glass button: `IrisCard(onClick = ...)` shrinks on press but never claims a drag, so the page scrolls from it.
- `Modifier.irisClickable(onClick, haptic = ...)` is a click with optional haptic and indication for rows and custom surfaces.

## Motion

- Springs and easings are in `IrisMotion` / `IrisEasing` (core) and `TouchMotionDefaults` (effects). Use them instead of new `tween`s so the whole app moves the same way.
- Opening a page must not bounce: the push is a critically damped spring (`pageDamping = 1`). A spring that overshoots belongs to touch feedback, not to navigation.
- The large title either fades away with the page (`TitleCollapse.Fade`, as measured) or runs along a curve into the bar (`TitleCollapse.Arc`).

## Scrolling

- `IrisApp` installs `IrisOverscrollFactory`: the content translates when a list is pulled past its end (one continuous spring: pulling,
  flinging into the edge and the way back are the same curve, a finger that touches the list again freezes it), and an edge tick is played.
  Do not wrap lists in other overscroll effects. Pass `overscrollFactory = null` to `IrisApp` for none.
- The stock Compose fling decay is used; the kit does not change how far a list coasts.

## Haptics

- `LocalColorOSHaptics.current.perform(IrisHaptic.X)`: `Tap` (round add button), `Tick`, `SliderStep`, `Selection`, `Edge`. On OPPO, OnePlus and realme phones
  the ColorOS constants are used, elsewhere the closest system effect, and nothing without a vibrator.
- Quiet by default: buttons, tabs, chips, cards and rows do not vibrate. Toggles, steps and list edges do.
- Haptics respect `IrisHaptics.enabled`; never call the `Vibrator` yourself.

## Glass

- Glass is a blurred copy of what lies behind it plus color layers (`GlassMaterial`). Blur needs Android 12; below, the flat color of the material over black is drawn.
- Do not stack glass on glass (a glass button on the glass pill): put a flat tint on the inner one.
