# Screen recipes

Each recipe is the shape of a screen the catalog already contains; open the named demo for the whole code.

## Settings-style list page (`demos/ExampleScreens.kt`, preferences)

```kotlin
val listState = rememberLazyListState()
IrisLargeTitleScaffold(
    title = "Settings",
    scrollOffset = listState.titleScrollOffset(),
    navigationIcon = { IrisBackButton(onBack) },
) { padding ->
    LazyColumn(Modifier.fillMaxSize(), state = listState, contentPadding = padding) {
        item { LargeTitle() }
        item { IrisSectionHeader("Sound", topPadding = 18.dp) }
        item {
            IrisGroupedList(Modifier.padding(horizontal = 16.dp)) {
                item { IrisListItem("Vibration", trailing = { IrisSwitch(vibrate, { vibrate = it }) }) }
                item { IrisListItem("Ringtone", value = "Default", showChevron = true, onClick = { }) }
            }
        }
    }
}
```

Group rows in one `IrisGroupedList` per card; a header between cards. A row with a switch toggles through the switch, a row that opens
something has `showChevron` and `onClick`. A row that opens a choice menu has `showDropdown` and an `IrisPopupMenuBox` around it with
`highlighted = expanded`.

## List page with an add button and a bottom pill

```kotlin
IrisLargeTitleScaffold(
    title = "Notes",
    scrollOffset = listState.titleScrollOffset(),
    bottomBar = { IrisBottomNavPill(items, selected, { selected = it }) },
    floatingActionButton = { IrisRoundPlusButton(onClick = { }) },
) { padding -> /* LazyColumn(contentPadding = padding) */ }
```

The scaffold lays the pill and the button out beside each other (`fabAbovePill = true` puts the button above, Clock style).

## Page with a floating action and a toolbar

`IrisFab` is a `floatingActionButton`. The demo (`demos/ComponentDemos.kt`, `FabDemo`) keeps it unfolded while the list is at the top and
folds it into a circle once the list has been scrolled (`expanded = atTop`, with `atTop` derived from the list state).
`IrisFloatingToolbar` goes in `bottomBar` and is shown (`visible`) while rows are selected; what does not fit goes under "More".

## Several pages

```kotlin
val stack = rememberPageStack<Screen>(Screen.Home)
IrisPageHost(stack) { screen ->
    when (screen) {
        Screen.Home -> HomePage(onOpen = { stack.push(Screen.Detail(it)) })
        is Screen.Detail -> DetailPage(screen, onBack = { stack.pop() })
    }
}
```

The host plays the ColorOS push and pop (no bounce) and follows the back swipe. Do not animate the pages yourself.

## Form in a dialog or sheet

Short input: `IrisInputDialog`. More than one field: `IrisDialog(content = { ... })` with `IrisUnderlineTextField`s and
`confirmEnabled`, or an `IrisBottomSheet`. Keep the dialog state in the screen (`var show by remember { mutableStateOf(false) }`) and
pass it as `visible`; the dialogs animate in and out themselves.

## Player

`IrisMusicProgress` under the title, `IrisIconButton(style = Filled)` for play, times as `elapsed` / `remaining`. While the user
scrubs (`onSeek` is called), stop advancing `progress` from the player and apply the seek when `onSeekFinished` arrives.

## Chat

`IrisMessageInputBar` as `bottomBar` of the scaffold, messages in the list with the scaffold's `padding` (`MessageInputDemo`). The scaffold
reserves the height of a one-line bar; when the field grows to several lines the bar grows upwards over the list, which scrolls
under the glass. Pass `leading` for an attach button.
