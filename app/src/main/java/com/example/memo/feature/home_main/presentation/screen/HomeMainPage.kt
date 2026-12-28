package com.example.memo.feature.home_main.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.memo.core.navigation.HomeTab
import com.example.memo.core.navigation.MemoDetail
import com.example.memo.feature.home_main.presentation.widget.CustomNavigationBar
import kotlinx.coroutines.launch

private data class NavigationTabItem(
    val tab: String,
    val title: String
)

@Composable
fun HomeMainPage(
    modifier: Modifier = Modifier,
    onOpenSettings: () -> Unit = {}
) {
    val tabs = listOf(
        NavigationTabItem("home", "Memos"),
        NavigationTabItem("gallery", "Gallery"),
        NavigationTabItem("map", "Map"),
        NavigationTabItem("calendar", "Calendar")
    )

    var selectedTab by rememberSaveable { mutableStateOf("home") }

    // Independent backstack for each tab
    val memoListBackStack = rememberNavBackStack(HomeTab.MemoList)
    val galleryBackStack = rememberNavBackStack(HomeTab.MemoGallery)
    val mapBackStack = rememberNavBackStack(HomeTab.MemoMap)
    val calendarBackStack = rememberNavBackStack(HomeTab.MemoCalendar)

    val currentBackStack = when (selectedTab) {
        "home" -> memoListBackStack
        "gallery" -> galleryBackStack
        "map" -> mapBackStack
        "calendar" -> calendarBackStack
        else -> memoListBackStack
    }

    Scaffold(
       modifier = modifier,
        bottomBar = {
            CustomNavigationBar()
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier.padding(innerPadding),
            backStack = currentBackStack,
            entryProvider = entryProvider {
                entry<HomeTab.MemoList> {
                    MemoListScreen(
                        onOpenDetail = { memoId ->
                            memoListBackStack.add(MemoDetail(memoId))
                        },
                        onOpenSettings = onOpenSettings
                    )
                }

                entry<MemoDetail> { detail ->
                    MemoDetailScreen(
                        memoId = detail.memoId,
                        onBack = {
                            if (memoListBackStack.size > 1) {
                                memoListBackStack.removeAt(memoListBackStack.lastIndex)
                            }
                        },
                        onOpenSettings = onOpenSettings
                    )
                }

                entry<HomeTab.MemoGallery> {
                    SimpleTabScreen(title = "Memo Gallery Screen")
                }

                entry<HomeTab.MemoMap> {
                    SimpleTabScreen(title = "Memo Map Screen")
                }

                entry<HomeTab.MemoCalendar> {
                    SimpleTabScreen(title = "Memo Calendar Screen")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MemoListScreen(
    onOpenDetail: (String) -> Unit,
    onOpenSettings: () -> Unit
) {
    var showbottomsheet by remember { mutableStateOf(false) }

    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Expanded, SheetValue.Hidden)
    )

    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Memo List") },
            actions = {
                Button(onClick = onOpenSettings) {
                    Text("Settings")
                }
            }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Home / Memos Tab")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
//                scope.launch { sheetState.expand() }
                showbottomsheet = true
            }) {
                Text("Open Memo Detail (Tab Stack)")
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(onClick = onOpenSettings) {
                Text("Open Full-Screen Settings (Root Stack)")
            }
        }

        if (showbottomsheet) {
            ModalBottomSheet(
                sheetState = sheetState,
//                containerColor = AppTheme.colors.background,
                dragHandle = null,
                contentWindowInsets = {
                    WindowInsets(0, 0, 0, 0)
//                    WindowInsets.statusBars
                },
                onDismissRequest = {
                    scope.launch {
                        sheetState.hide()

                        if (!sheetState.isVisible) {
                            showbottomsheet = false
                        }
                    }
                }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                        .background(color = Color.Green),
                    contentAlignment = Alignment.Center
                ) {
                    OutlinedButton(onClick = {
                        scope.launch {
                            sheetState.hide()

                            if (!sheetState.isVisible) {
                                showbottomsheet = false
                            }
                        }
                    }) {
                        Text("Close")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MemoDetailScreen(
    memoId: String,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Memo Detail") },
            navigationIcon = {
                Button(onClick = onBack) {
                    Text("Back")
                }
            }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Memo Detail ID: $memoId")
            Spacer(modifier = Modifier.height(16.dp))
            Row {
                Button(onClick = onBack) {
                    Text("Back to Memo List")
                }
                Spacer(modifier = Modifier.width(12.dp))
                OutlinedButton(onClick = onOpenSettings) {
                    Text("Open Settings")
                }
            }
        }
    }
}

@Composable
private fun SimpleTabScreen(title: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title)
    }
}
