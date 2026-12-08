package ru.freejam.ege.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import ru.freejam.ege.data.ExamTasks
import ru.freejam.ege.data.Task10Sheet
import ru.freejam.ege.data.Task11Sheet
import ru.freejam.ege.data.Task12Sheet
import ru.freejam.ege.data.Task13Sheet
import ru.freejam.ege.data.Task14Sheet
import ru.freejam.ege.data.Task15Sheet
import ru.freejam.ege.data.Task16Sheet
import ru.freejam.ege.data.Task17Sheet
import ru.freejam.ege.data.Task18Sheet
import ru.freejam.ege.data.Task19Sheet
import ru.freejam.ege.data.Task1Sheet
import ru.freejam.ege.data.Task20Sheet
import ru.freejam.ege.data.Task21Sheet
import ru.freejam.ege.data.Task22Sheet
import ru.freejam.ege.data.Task23Sheet
import ru.freejam.ege.data.Task24Sheet
import ru.freejam.ege.data.Task25Sheet
import ru.freejam.ege.data.Task26Sheet
import ru.freejam.ege.data.Task27Sheet
import ru.freejam.ege.data.Task2Sheet
import ru.freejam.ege.data.Task3Sheet
import ru.freejam.ege.data.Task4Sheet
import ru.freejam.ege.data.Task5Sheet
import ru.freejam.ege.data.Task6Sheet
import ru.freejam.ege.data.Task7Sheet
import ru.freejam.ege.data.Task8Sheet
import ru.freejam.ege.data.Task9Sheet
import ru.freejam.ege.data.TaskStub
import ru.freejam.ege.ui.theme.ThemeMode

private enum class Tab(val title: String, val glyph: String) {
    TASKS("Задания", "№"),
    CHEATSHEETS("Шпаргалки", "≡"),
    TEMPLATES("Шаблоны", "{ }"),
    PROFILE("Профиль", "◉"),
}

/** Below this width (dp) the app uses a bottom bar; at or above it, a side rail. */
private const val COMPACT_MAX_WIDTH_DP = 600

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(themeMode: ThemeMode, onThemeModeChange: (ThemeMode) -> Unit) {
    val compact = LocalConfiguration.current.screenWidthDp < COMPACT_MAX_WIDTH_DP
    val pagerState = rememberPagerState(pageCount = { Tab.entries.size })
    val scope = rememberCoroutineScope()

    var detailOpen by remember { mutableStateOf(false) }
    // Keep the last opened task so the detail does not go blank while it slides away.
    var detailTask by remember { mutableStateOf(ExamTasks.first()) }

    fun goTo(tab: Tab) {
        scope.launch { pagerState.animateScrollToPage(tab.ordinal) }
    }

    val currentTab = Tab.entries[pagerState.currentPage]
    val title = if (detailOpen) "Задание ${detailTask.number}" else currentTab.title

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = title, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    if (detailOpen) {
                        IconButton(onClick = { detailOpen = false }) {
                            Text("←", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { onThemeModeChange(themeMode.next()) }) {
                        Text(themeMode.glyph(), style = MaterialTheme.typography.titleMedium)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                ),
            )
        },
        bottomBar = {
            if (compact && !detailOpen) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    Tab.entries.forEach { t ->
                        NavigationBarItem(
                            selected = currentTab == t,
                            onClick = { goTo(t) },
                            icon = { Text(t.glyph, style = MaterialTheme.typography.titleMedium) },
                            label = { Text(t.title) },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = MaterialTheme.colorScheme.surfaceVariant,
                            ),
                        )
                    }
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { inner ->
        Row(modifier = Modifier.padding(inner).fillMaxSize()) {
            if (!compact && !detailOpen) {
                NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                    Tab.entries.forEach { t ->
                        NavigationRailItem(
                            selected = currentTab == t,
                            onClick = { goTo(t) },
                            icon = { Text(t.glyph, style = MaterialTheme.typography.titleMedium) },
                            label = { Text(t.title) },
                        )
                    }
                }
            }

            Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                // Tabs swipe horizontally; tapping the bar animates the same pager.
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    beyondViewportPageCount = 1,
                    key = { Tab.entries[it].name },
                ) { page ->
                    when (Tab.entries[page]) {
                        Tab.TASKS -> TaskGrid(Modifier.fillMaxSize()) { task ->
                            detailTask = task
                            detailOpen = true
                        }
                        Tab.CHEATSHEETS -> CheatsheetsTab(Modifier.fillMaxSize())
                        Tab.TEMPLATES -> Placeholder("Шаблоны решений", Modifier.fillMaxSize())
                        Tab.PROFILE -> ProfilePlaceholder(themeMode, onThemeModeChange, Modifier.fillMaxSize())
                    }
                }
            }
        }

        // Task detail slides in over the whole content area (outside the Row, so the Box scope applies).
        Box(modifier = Modifier.padding(inner).fillMaxSize()) {
            AnimatedVisibility(
                visible = detailOpen,
                modifier = Modifier.fillMaxSize(),
                enter = slideInHorizontally(initialOffsetX = { it / 4 }) + fadeIn(),
                exit = slideOutHorizontally(targetOffsetX = { it / 4 }) + fadeOut(),
            ) {
                Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
                    // Tasks with a written sheet open it; the rest still show the placeholder.
                    when (detailTask.number) {
                        1 -> CheatsheetView(Task1Sheet)
                        2 -> CheatsheetView(Task2Sheet)
                        3 -> CheatsheetView(Task3Sheet)
                        4 -> CheatsheetView(Task4Sheet)
                        5 -> CheatsheetView(Task5Sheet)
                        6 -> CheatsheetView(Task6Sheet)
                        7 -> CheatsheetView(Task7Sheet)
                        8 -> CheatsheetView(Task8Sheet)
                        9 -> CheatsheetView(Task9Sheet)
                        10 -> CheatsheetView(Task10Sheet)
                        11 -> CheatsheetView(Task11Sheet)
                        12 -> CheatsheetView(Task12Sheet)
                        13 -> CheatsheetView(Task13Sheet)
                        14 -> CheatsheetView(Task14Sheet)
                        15 -> CheatsheetView(Task15Sheet)
                        16 -> CheatsheetView(Task16Sheet)
                        17 -> CheatsheetView(Task17Sheet)
                        18 -> CheatsheetView(Task18Sheet)
                        19 -> CheatsheetView(Task19Sheet)
                        20 -> CheatsheetView(Task20Sheet)
                        21 -> CheatsheetView(Task21Sheet)
                        22 -> CheatsheetView(Task22Sheet)
                        23 -> CheatsheetView(Task23Sheet)
                        24 -> CheatsheetView(Task24Sheet)
                        25 -> CheatsheetView(Task25Sheet)
                        26 -> CheatsheetView(Task26Sheet)
                        27 -> CheatsheetView(Task27Sheet)
                        else -> TaskPlaceholder(detailTask, Modifier.fillMaxSize())
                    }
                }
            }
        }
    }
}

private fun ThemeMode.next(): ThemeMode = when (this) {
    ThemeMode.SYSTEM -> ThemeMode.LIGHT
    ThemeMode.LIGHT -> ThemeMode.DARK
    ThemeMode.DARK -> ThemeMode.SYSTEM
}

private fun ThemeMode.glyph(): String = when (this) {
    ThemeMode.SYSTEM -> "◐"
    ThemeMode.LIGHT -> "☀"
    ThemeMode.DARK -> "☾"
}

@Composable
private fun TaskGrid(modifier: Modifier, onOpen: (TaskStub) -> Unit) {
    // Adaptive columns: phones get 3, tablets and foldables get more, no breakpoints to maintain.
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 96.dp),
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text("ЕГЭ 2027 · 27 заданий", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
                Text("Б — базовый · П — повышенный · В — высокий", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        items(ExamTasks) { task ->
            TaskTile(task) { onOpen(task) }
        }
    }
}

@Composable
private fun TaskTile(task: TaskStub, onClick: () -> Unit) {
    val accent = when (task.level) {
        "Б" -> MaterialTheme.colorScheme.primary
        "П" -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.tertiary
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = task.number.toString(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${task.level} · ${task.minutes} мин",
                style = MaterialTheme.typography.labelSmall,
                color = accent,
            )
        }
    }
}

@Composable
private fun TaskPlaceholder(task: TaskStub, modifier: Modifier) {
    Column(
        modifier = modifier.padding(16.dp).widthIn(max = 640.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Block("Теория", "Заглушка: здесь будет краткая теория по заданию ${task.number}.")
        Block("Пример и разбор", "Заглушка: пример условия, пошаговое решение, ответ.")
        Block("Код", "Заглушка: блок кода с подсветкой синтаксиса.")
        Text(
            "Уровень ${task.level} · ${task.minutes} мин · ${task.points} б.",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun Placeholder(text: String, modifier: Modifier) {
    Box(modifier = modifier.padding(16.dp), contentAlignment = Alignment.Center) {
        Block(text, "Заглушка: содержимое раздела появится на следующем этапе.")
    }
}

@Composable
private fun ProfilePlaceholder(themeMode: ThemeMode, onThemeModeChange: (ThemeMode) -> Unit, modifier: Modifier) {
    Column(
        modifier = modifier.padding(16.dp).widthIn(max = 640.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Тема оформления", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)
        ThemeMode.entries.forEach { m ->
            val selected = m == themeMode
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onThemeModeChange(m) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (selected) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        when (m) {
                            ThemeMode.SYSTEM -> "Как в системе"
                            ThemeMode.LIGHT -> "Светлая"
                            ThemeMode.DARK -> "Тёмная"
                        },
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    if (selected) Text("●", color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

@Composable
private fun Block(title: String, body: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
            Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
