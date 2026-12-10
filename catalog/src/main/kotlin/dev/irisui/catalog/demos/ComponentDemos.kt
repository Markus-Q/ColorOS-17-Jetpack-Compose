package dev.irisui.catalog.demos

import dev.irisui.effects.rememberIrisFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.irisui.buttons.IrisFab
import dev.irisui.buttons.IrisIconButton
import dev.irisui.content.IrisSectionHeader
import dev.irisui.core.IrisIcons
import dev.irisui.core.IrisText
import dev.irisui.core.IrisTheme
import dev.irisui.inputs.IrisMessageInputBar
import dev.irisui.inputs.IrisSwitch
import dev.irisui.navigation.IrisBackButton
import dev.irisui.navigation.IrisLargeTitleScaffold
import dev.irisui.navigation.titleScrollOffset
import dev.irisui.popups.IrisFloatingToolbar
import dev.irisui.popups.ToolbarAction

@Composable
fun FabDemo(onBack: () -> Unit) {
    val listState = rememberLazyListState()
    // Unfolded while the list is at the top, a round button as soon as it has been scrolled.
    val atTop by remember { derivedStateOf { listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset < 60 } }
    var taps by remember { mutableStateOf(0) }
    IrisLargeTitleScaffold(
        title = "Floating action button",
        subtitle = "Folds into a circle when the list scrolls",
        scrollOffset = listState.titleScrollOffset(),
        navigationIcon = { IrisBackButton(onBack) },
        floatingActionButton = {
            IrisFab(onClick = { taps++ }, icon = IrisIcons.Plus, label = "New note", expanded = atTop)
        },
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize(), flingBehavior = rememberIrisFlingBehavior(), state = listState, contentPadding = padding) {
            item { LargeTitle() }
            item { IrisSectionHeader("Round") }
            item {
                Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    IrisFab(onClick = { taps++ }, icon = IrisIcons.Plus)
                    IrisFab(onClick = { taps++ }, icon = IrisIcons.Heart)
                }
            }
            item { IrisSectionHeader("Extended") }
            item {
                Box(Modifier.padding(horizontal = 16.dp)) {
                    IrisFab(onClick = { taps++ }, icon = IrisIcons.Bell, label = "Remind me")
                }
            }
            item { Box(Modifier.padding(16.dp)) { Caption("Tapped $taps times. Scroll down: the button at the bottom folds into a circle.") } }
            sampleRows(20, "Note")
        }
    }
}

@Composable
fun FloatingToolbarDemo(onBack: () -> Unit) {
    val listState = rememberLazyListState()
    var visible by remember { mutableStateOf(true) }
    var last by remember { mutableStateOf("-") }
    val actions = remember {
        listOf(
            ToolbarAction("Share", IrisIcons.Globe, { last = "Share" }),
            ToolbarAction("Pin", IrisIcons.Star, { last = "Pin" }),
            ToolbarAction("Remind", IrisIcons.Bell, { last = "Remind" }),
            ToolbarAction("Favorite", IrisIcons.Heart, { last = "Favorite" }),
            ToolbarAction("Alarm", IrisIcons.Alarm, { last = "Alarm" }),
            ToolbarAction("Delete", IrisIcons.Trash, { last = "Delete" }, destructive = true),
        )
    }
    IrisLargeTitleScaffold(
        title = "Floating toolbar",
        subtitle = "Actions side by side, the rest under More",
        scrollOffset = listState.titleScrollOffset(),
        navigationIcon = { IrisBackButton(onBack) },
        bottomBar = { IrisFloatingToolbar(actions, visible = visible) },
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize(), flingBehavior = rememberIrisFlingBehavior(), state = listState, contentPadding = padding) {
            item { LargeTitle() }
            demoSection("Toolbar") {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    IrisText("Show the toolbar", style = IrisTheme.typography.body)
                    IrisSwitch(visible, { visible = it })
                }
                Caption("Last action: $last. With six actions the toolbar keeps as many as fit and puts the others under More; turn the phone sideways to see them all.")
            }
            sampleRows(20, "Item")
        }
    }
}

@Composable
fun MessageInputDemo(onBack: () -> Unit) {
    val messages = remember { mutableStateListOf("Hello!", "This is the message input bar of the Iris kit.") }
    var draft by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    IrisLargeTitleScaffold(
        title = "Message input bar",
        subtitle = "Grows with the text, the send button appears when there is something to send",
        scrollOffset = listState.titleScrollOffset(),
        navigationIcon = { IrisBackButton(onBack) },
        bottomBar = {
            IrisMessageInputBar(
                value = draft,
                onValueChange = { draft = it },
                onSend = { messages.add(it.trim()); draft = "" },
                leading = { IrisIconButton(IrisIcons.Plus, onClick = {}, contentDescription = "Attach", size = 44.dp) },
            )
        },
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize(), flingBehavior = rememberIrisFlingBehavior(), state = listState, contentPadding = padding) {
            item { LargeTitle() }
            item { IrisSectionHeader("Messages") }
            items(messages.size) { index ->
                Box(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {
                    IrisText(messages[index], style = IrisTheme.typography.body)
                }
            }
        }
    }
}
