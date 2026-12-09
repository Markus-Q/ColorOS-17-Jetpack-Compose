# iris-popups

Package `dev.irisui.popups`. Dialog, bottom sheet, popup menu.

[All modules](README.md)

## BottomSheet.kt

### IrisBottomSheet

Bottom sheet. It slides up from the bottom, can be dragged down to dismiss (with rubber band
resistance upwards and a springy return) and dims the page behind it.

```kotlin
@Composable
fun IrisBottomSheet(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    fullHeight: Boolean = false,
    showHandle: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
)
```

<sub>Source: [BottomSheet.kt:55](../../iris-popups/src/main/kotlin/dev/irisui/popups/BottomSheet.kt#L55)</sub>

## Dialog.kt

### IrisDialog

Confirmation dialog. It docks near the bottom of the screen like on ColorOS: a dimmed page,
a rounded glass card, a centered title and two pill buttons side by side.

```kotlin
@Composable
fun IrisDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    title: String,
    confirmText: String,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
    message: String? = null,
    dismissText: String? = "Cancel",
    destructive: Boolean = false,
    content: (@Composable ColumnScope.() -> Unit)? = null,
    /** Greys the confirm button out (for example while a text field is still empty). */
    confirmEnabled: Boolean = true,
)
```

<sub>Source: [Dialog.kt:54](../../iris-popups/src/main/kotlin/dev/irisui/popups/Dialog.kt#L54)</sub>

### IrisDialogContainer

Dialog shell without any content, for fully custom dialogs. The card rides above the navigation bar and the keyboard.

```kotlin
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun IrisDialogContainer(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
)
```

<sub>Source: [Dialog.kt:139](../../iris-popups/src/main/kotlin/dev/irisui/popups/Dialog.kt#L139)</sub>

## Dialogs.kt

### IrisSingleChoiceDialog

Dialog with a list of options of which exactly one is chosen. Tapping a row calls `onSelect` with its index; closing the
dialog afterwards is up to you (set `visible` to false), so you decide whether the choice needs a check first. The radio
button sits at the end of each row. Long lists scroll inside the card.

```kotlin
@Composable
fun IrisSingleChoiceDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    title: String,
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    dismissText: String? = "Cancel",
)
```

<sub>Source: [Dialogs.kt:38](../../iris-popups/src/main/kotlin/dev/irisui/popups/Dialogs.kt#L38)</sub>

### IrisLoadingDialog

A dialog that only says that something is going on: a turning ring and a `message`. It cannot be dismissed by a tap
outside or the back button unless `cancelable` is true (then `onDismissRequest` is called).

```kotlin
@Composable
fun IrisLoadingDialog(
    visible: Boolean,
    message: String,
    modifier: Modifier = Modifier,
    cancelable: Boolean = false,
    onDismissRequest: () -> Unit = {},
)
```

<sub>Source: [Dialogs.kt:97](../../iris-popups/src/main/kotlin/dev/irisui/popups/Dialogs.kt#L97)</sub>

### IrisInputDialog

Dialog with one line of text to type: `title`, an optional `message`, and an underlined field that takes the focus (and
with it the keyboard) as soon as the dialog is there. The confirm button stays grey while the field is empty unless
`allowEmpty` is true. `onConfirm` gets the text that was typed.

```kotlin
@Composable
fun IrisInputDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    onConfirm: (String) -> Unit,
    modifier: Modifier = Modifier,
    message: String? = null,
    placeholder: String? = null,
    confirmText: String = "OK",
    dismissText: String? = "Cancel",
    maxLength: Int? = null,
    allowEmpty: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
)
```

<sub>Source: [Dialogs.kt:122](../../iris-popups/src/main/kotlin/dev/irisui/popups/Dialogs.kt#L122)</sub>

## FloatingToolbar.kt

### ToolbarAction

One action of an `IrisFloatingToolbar`.

```kotlin
@Immutable
class ToolbarAction(
    val label: String,
    val icon: ImageVector,
    val onClick: () -> Unit,
    val enabled: Boolean = true,
    /** Shown in the warning colour (a delete action). */
    val destructive: Boolean = false,
)
```

<sub>Source: [FloatingToolbar.kt:42](../../iris-popups/src/main/kotlin/dev/irisui/popups/FloatingToolbar.kt#L42)</sub>

### IrisFloatingToolbar

A floating glass pill with actions side by side, for what can be done with a selection (share, move, delete ...): each
action is an icon with its label. The pill is only as wide as its actions. When they do not fit the width that is
available, the first ones stay and the last ones move into a "More" menu that opens above the toolbar, so the toolbar never
outgrows the screen. With `visible` false the toolbar shrinks away and is gone; it springs back when `visible` is true again.

```kotlin
@Composable
fun IrisFloatingToolbar(
    actions: List<ToolbarAction>,
    modifier: Modifier = Modifier,
    visible: Boolean = true,
    backdrop: Backdrop? = LocalBackdrop.current,
)
```

<sub>Source: [FloatingToolbar.kt:62](../../iris-popups/src/main/kotlin/dev/irisui/popups/FloatingToolbar.kt#L62)</sub>

## PopupHost.kt

### IrisPopupHost

Wrap the whole app (or one screen) in this host. Dialogs, sheets and menus are drawn in a layer
above `content` and blur it through the host's backdrop.

```kotlin
@Composable
fun IrisPopupHost(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
)
```

<sub>Source: [PopupHost.kt:31](../../iris-popups/src/main/kotlin/dev/irisui/popups/PopupHost.kt#L31)</sub>

## PopupMenu.kt

### IrisPopupMenuBox

Anchors a popup menu to `anchor`. The menu opens as a blurred glass card that pops out of a point near the anchor
(79 % across, 33 % down the panel), the way the "more" menus of ColorOS apps do, and closes the same way, faster.

```kotlin
@Composable
fun IrisPopupMenuBox(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    /**
     * For a menu opened from a full width list row (a dropdown preference): the panel is centered on the screen and
     * its top edge sits at the vertical center of the row, instead of hugging the anchor's edge like a "more" menu.
     */
    centerOnScreen: Boolean = false,
    menu: @Composable ColumnScope.() -> Unit,
    anchor: @Composable () -> Unit,
)
```

<sub>Source: [PopupMenu.kt:144](../../iris-popups/src/main/kotlin/dev/irisui/popups/PopupMenu.kt#L144)</sub>

### IrisMenuItem

One row of a popup menu: 40 dp high, text 20 dp from the panel edge (15 sp). Pressing, sliding and selecting is
handled by the panel, so rows have no touch feedback of their own. Closes the menu after `onClick`.

```kotlin
@Composable
fun IrisMenuItem(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    checked: Boolean = false,
    destructive: Boolean = false,
    /** A disabled row is dimmed and cannot be chosen; the finger slides over it without lighting it. */
    enabled: Boolean = true,
)
```

<sub>Source: [PopupMenu.kt:415](../../iris-popups/src/main/kotlin/dev/irisui/popups/PopupMenu.kt#L415)</sub>

### IrisMenuSubmenu

A row that opens a submenu: the rows of `content` replace the rows of the menu (under a back row with `text`) and the card
changes size to fit them. The back button or the back row return to the menu; choosing a row of the submenu closes the
whole menu like any other row. Submenus can be nested.

```kotlin
@Composable
fun IrisMenuSubmenu(
    text: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
)
```

<sub>Source: [PopupMenu.kt:434](../../iris-popups/src/main/kotlin/dev/irisui/popups/PopupMenu.kt#L434)</sub>

### IrisMenuHeader

A small grey line of text above rows, for a hint or the name of a group. It cannot be chosen.

```kotlin
@Composable
fun IrisMenuHeader(text: String, modifier: Modifier = Modifier)
```

<sub>Source: [PopupMenu.kt:458](../../iris-popups/src/main/kotlin/dev/irisui/popups/PopupMenu.kt#L458)</sub>

### IrisMenuDivider

Divider between groups of rows: the same hairline as the dividers of lists and menus (`IrisTheme` divider colour, one
device pixel high), inset by the 20 dp side padding of the rows.

```kotlin
@Composable
fun IrisMenuDivider(modifier: Modifier = Modifier)
```

<sub>Source: [PopupMenu.kt:523](../../iris-popups/src/main/kotlin/dev/irisui/popups/PopupMenu.kt#L523)</sub>

