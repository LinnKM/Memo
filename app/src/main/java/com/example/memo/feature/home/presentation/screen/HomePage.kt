package com.example.memo.feature.home.presentation.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.memo.R
import com.example.memo.core.extension.HeightBox
import com.example.memo.feature.home.presentation.widget.HomeTopBar
import com.example.memo.feature.home.presentation.widget.RecentMemoItem
import com.example.memo.feature.home.presentation.widget.TodayMemoItem
import com.example.memo.feature.memo.data.model.MemoModel
import com.example.memo.feature.memo.data.model.memoDummy
import com.example.memo.shared.presentation.widget.LabelInfoWidget
import com.example.memo.ui.theme.AppTheme
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZonedDateTime

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomePage(
    modifier: Modifier = Modifier
) {
    val todayMemo = listOf(
        MemoModel(
            title = "Coffee Date w Ame",
            description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
            images = listOf("https://images.unsplash.com/photo-1507525428034-b723cf961d3e"),
            createdAt = "10:30 AM"
        ),

        MemoModel(
            title = "Coffee Date w Ame",
            description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
            images = listOf("https://images.unsplash.com/photo-1507525428034-b723cf961d3e"),
            createdAt = "10:30 AM"
        ),

        MemoModel(
            title = "Coffee Date w Ame",
            description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
            images = listOf("https://images.unsplash.com/photo-1507525428034-b723cf961d3e"),
            createdAt = "10:30 AM"
        ),

        MemoModel(
            title = "Coffee Date w Ame",
            description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
            images = listOf("https://images.unsplash.com/photo-1507525428034-b723cf961d3e"),
            createdAt = "10:30 AM"
        )
    )

    val pagerState = rememberPagerState(pageCount = { todayMemo.size })

    Scaffold(
        modifier = modifier,
        containerColor = AppTheme.colorScheme.background,
        topBar = {
            HomeTopBar(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .padding(horizontal = 16.dp)
                    .statusBarsPadding()
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(state = rememberScrollState())
                .padding(paddingValues),
        ) {

            12.HeightBox()
//            Box(
//                modifier = Modifier.fillMaxSize(),
//                contentAlignment = Alignment.Center
//            ) {
//                LabelInfoWidget(
//                    icon = R.drawable.iconsax_folder,
//                    title = "Your story begins here",
//                    description = "Every unforgettable story starts with a single moment.\nCreate your first memory today.",
//                    actionLabel = "Tap + to create one",
//                    onClick = {},
//                )
//            }

            Column {
                Text(
                    "Today",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppTheme.colors.textSecondary,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Column {
                    8.HeightBox()

                    HorizontalPager(
                        state = pagerState,
                        pageSize = PageSize.Fixed(250.dp),
                        pageSpacing = 10.dp,
                        contentPadding = PaddingValues(start = 16.dp, end = 100.dp),
                    ) { page ->
                        val item = todayMemo[page]
                        TodayMemoItem(item)
                    }

                    24.HeightBox()
                }

//                LabelInfoWidget(
//                    modifier = Modifier
//                        .padding(top = 50.dp, bottom = 57.dp)
//                        .padding(horizontal = 74.dp),
//                    contentPadding = PaddingValues(bottom = 4.dp),
//                    icon = R.drawable.iconsax_note,
//                    iconSize = 44.dp,
//                    title = "A fresh page",
//                    description = "Every day begins with a blank page. Fill it with moments that matter.",
//                    actionLabel = "Tap + to create one"
//                )
            }

            Column(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text(
                    "Recent",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppTheme.colors.textSecondary
                )

                8.HeightBox()

                memoDummy.forEach { memo ->
                    RecentMemoItem(
                        memo,
                        onClick = {}
                    )

                    8.HeightBox()
                }
            }

            120.HeightBox()
        }
    }
}