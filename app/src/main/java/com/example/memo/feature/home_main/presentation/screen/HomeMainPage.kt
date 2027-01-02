package com.example.memo.feature.home_main.presentation.screen

import android.os.Build
import androidx.annotation.RequiresApi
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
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
import com.example.memo.feature.home.presentation.screen.HomePage
import com.example.memo.feature.home_main.presentation.data.model.HomeNavigationItem
import com.example.memo.feature.home_main.presentation.widget.CustomNavigationBar
import com.example.memo.feature.memo_gallery.presentation.screen.MemoGalleryPage
import com.example.memo.feature.memo_map.presentation.screen.MemoMapPage
import kotlinx.coroutines.launch

private data class NavigationTabItem(
    val tab: String,
    val title: String
)

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeMainPage(
    modifier: Modifier = Modifier,
    onOpenSettings: () -> Unit = {}
) {
    var selectedTab by rememberSaveable { mutableStateOf<HomeNavigationItem>(HomeNavigationItem.HOME) }

    // Independent backstack for each tab
    val memoListBackStack = rememberNavBackStack(HomeTab.MemoList)
    val galleryBackStack = rememberNavBackStack(HomeTab.MemoGallery)
    val mapBackStack = rememberNavBackStack(HomeTab.MemoMap)
    val calendarBackStack = rememberNavBackStack(HomeTab.MemoCalendar)

    val currentBackStack = when (selectedTab) {
        HomeNavigationItem.HOME -> memoListBackStack
        HomeNavigationItem.GALLERY -> galleryBackStack
        HomeNavigationItem.MAP -> mapBackStack
        HomeNavigationItem.CALENDAR -> calendarBackStack
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            CustomNavigationBar(
                onClick = { selectedTab = it },
                selectedTab = selectedTab,
            )
        }
    ) { innerPadding ->
        innerPadding
        NavDisplay(
//            modifier = Modifier.padding(innerPadding),
            backStack = currentBackStack,
            entryProvider = entryProvider {
                entry<HomeTab.MemoList> {
                    HomePage()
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
                    MemoGalleryPage()
                }

                entry<HomeTab.MemoMap> {
                    MemoMapPage()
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
