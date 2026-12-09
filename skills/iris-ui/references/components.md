# Which component for what

Signatures are abbreviated; the full ones with every parameter are in `docs/api/<module>.md`. State is always hoisted.

## Pages and navigation (`iris-navigation`)

| Need | Use |
| --- | --- |
| Page with a large title that collapses into the bar | `IrisLargeTitleScaffold(title, scrollOffset = listState.titleScrollOffset(), subtitle, navigationIcon, actions, bottomBar, floatingActionButton, titleCollapse) { padding -> ... }`, first list item `LargeTitle()`. `titleCollapse = TitleCollapse.Arc` lets the title travel into the bar along a curve instead of scrolling away |
| Page with only a compact bar | `IrisScaffold(topBar = { IrisTopBar(title, navigationIcon, actions) }) { padding -> ... }` |
| Back button | `IrisBackButton(onClick)` as `navigationIcon` |
| Tab bar at the bottom | `IrisBottomNavPill(items: List<NavItem>, selectedIndex, onSelectedChange)` as `bottomBar` |
| Switch between 2 to 4 views | `IrisSegmentedTabs(options, selectedIndex, onSelectedChange)` |
| Filter chips | `IrisChipRow`, `IrisChip` |
| Several screens with push / pop and back swipe | `val stack = rememberPageStack(Home)`, `IrisPageHost(stack) { page -> ... }`, `stack.push(x)`, `stack.pop()` |

## Buttons (`iris-buttons`)

| Need | Use |
| --- | --- |
| Main action | `IrisPrimaryButton(text, onClick, leadingIcon, color, glow)` |
| Secondary action | `IrisSecondaryButton(text, onClick, leadingIcon)` |
| Quiet action | `IrisTextButton` |
| Round icon button (bars) | `IrisIconButton(icon, onClick, contentDescription, style = IconButtonStyle.Glass / Filled / Plain)` |
| Big "add" | `IrisRoundPlusButton(onClick)` or, to be handed to a scaffold, `floatingActionButton = { ... }` |
| Floating action with a label that folds into a circle | `IrisFab(onClick, icon, label, expanded)`: drive `expanded` from the scroll direction |

## Inputs (`iris-inputs`)

| Need | Use |
| --- | --- |
| On / off | `IrisSwitch(checked, onCheckedChange, enabled, loading)`: `loading = true` while a change is being applied (the thumb shrinks and a ring turns; input is off) |
| Value on a range | `IrisSlider(value, onValueChange, valueRange, steps, startIcon, endIcon, onValueChangeFinished)` |
| Single line or multi line text | `IrisTextField(value, onValueChange, label, placeholder, leadingIcon, supportingText, isError)` |
| Text field inside a dialog | `IrisUnderlineTextField` (or `IrisInputDialog`) |
| Search | `IrisSearchBar(query, onQueryChange, onSearch, glass)` |
| Chat input | `IrisMessageInputBar(value, onValueChange, onSend, leading)`: grows to `maxLines`, the send button appears when there is text |
| Pick a number on a wheel | `IrisNumberPicker` |
| Check / choose one | `IrisCheckbox`, `IrisRadioButton` |
| Progress | `IrisProgressBar(progress)`, `IrisProgressBar()` (unknown length), `IrisCircularProgress`, `IrisLoadingSpinner` |
| Player position | `IrisMusicProgress(progress, onSeek, onSeekFinished, playing, elapsed, remaining)`: tap slides, drag scrubs, a conic light circles the head while `playing` |

## Content (`iris-content`)

| Need | Use |
| --- | --- |
| Group of rows in a card | `IrisGroupedList { item { IrisListItem(...) } }`, between groups `IrisSectionHeader("Title")` |
| A row | `IrisListItem(headline, supporting, leading, value, showChevron, showDropdown, trailing, onClick)` |
| Icon in a row | `IrisListIcon`, or on a colored tile `IrisIconTile(icon, color)` |
| Free card | `IrisCard(modifier, onClick, color, shape) { ... }` |
| Hint of something new | `IrisRedDot`, `IrisBadge(count)` |
| Separator | `IrisDivider` |

## Popups (`iris-popups`), they need `IrisApp` or `IrisPopupHost` above them

| Need | Use |
| --- | --- |
| Confirm | `IrisDialog(visible, onDismissRequest, title, confirmText, onConfirm, message, dismissText, destructive, content)` |
| Choose one of a few | `IrisSingleChoiceDialog(visible, onDismissRequest, title, options, selectedIndex, onSelect)` |
| Ask for a short text | `IrisInputDialog(visible, onDismissRequest, title, value, onValueChange, onConfirm, placeholder, maxLength, allowEmpty)` |
| Wait | `IrisLoadingDialog(visible, message, cancelable)` |
| Custom dialog | `IrisDialogContainer` |
| Sheet | `IrisBottomSheet(visible, onDismissRequest, fullHeight, showHandle) { ... }` |
| Menu on a button or row | `IrisPopupMenuBox(expanded, onDismissRequest, menu = { IrisMenuItem(text, onClick, icon, checked, destructive, enabled); IrisMenuDivider(); IrisMenuHeader(text); IrisMenuSubmenu(text) { ... } }, anchor = { ... })` |
| Actions at the bottom of a list screen | `IrisFloatingToolbar(listOf(ToolbarAction(label, icon, onClick, destructive = false)), visible)`: what does not fit goes under "More" |

## Effects and shapes (`iris-effects`, `iris-core`)

| Need | Use |
| --- | --- |
| Glass surface | `Modifier.glass(shape, style = GlassDefaults.bottomBar() / popup() / dialog() / ..., backdrop)` |
| Press feedback on a custom element | `Modifier.touchMotion(shape = ...)` |
| Light under the finger / always-on glow | `Modifier.touchGlow(...)`, `Modifier.persistentGlow(color)` |
| Shadow on every Android version | `Modifier.softShadow(shape, blur, color, offsetY, spread, cutOut)` |
| Two shapes that melt into each other | `MetaballShape(gap, reach)`: pill on the left, circle on the right, one pill at gap 0 and two bodies at `reach` |
| Draggable with physics, reorderable | `Modifier.physicsDrag`, `ReorderableColumn` |
| Haptic | `LocalColorOSHaptics.current.perform(IrisHaptic.Tap / Tick / SliderStep / Selection / Edge)` |
