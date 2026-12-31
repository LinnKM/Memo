package com.example.memo.feature.home.presentation.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.memo.R
import com.example.memo.core.extension.HeightBox
import com.example.memo.core.extension.WidthBox
import com.example.memo.core.extension.bounceClick
import com.example.memo.core.extension.softShadow
import com.example.memo.feature.memo.data.model.MemoModel
import com.example.memo.shared.presentation.widget.AppDateLabelWidget
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.MemoTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun RecentMemoItem(
    memo: MemoModel,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val cardShape = remember { RoundedCornerShape(18.dp) }
    val imageShape = remember { RoundedCornerShape(10.dp) }

    val formattedTime = remember(memo.createdAt) {
        MemoDateFormatter.formatTime(memo.createdAt)
    }

    val parsedCal = remember(memo.createdAt) {
        MemoDateFormatter.parseCalendar(memo.createdAt)
    }

    val dayText = remember(parsedCal) { parsedCal?.get(Calendar.DAY_OF_MONTH)?.toString() }
    val dayOfWeekText = remember(parsedCal) {
        parsedCal?.let { SimpleDateFormat("EEE", Locale.ENGLISH).format(it.time) }
    }
    val monthText = remember(parsedCal) {
        parsedCal?.let { SimpleDateFormat("MMM", Locale.ENGLISH).format(it.time) }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier.bounceClick(onClick = onClick, scaleDown = 0.98f)
                } else {
                    Modifier
                }
            )
            .softShadow(
                shape = cardShape,
                fillColor = Color.Black.copy(0.1f),
                blurRadius = 10.dp
            )
            .clip(cardShape)
            .background(AppTheme.colors.upperBackground)
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left: Square Image with Image Count Badge
            Box(
                modifier = Modifier
                    .size(78.dp)
                    .clip(imageShape)
                    .background(AppTheme.colors.greyC2Color.copy(alpha = 0.2f))
            ) {
                if (memo.images.isNotEmpty()) {
                    AsyncImage(
                        model = memo.images.first(),
                        contentDescription = memo.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Image Count Badge (Bottom Right)
                if (memo.images.isNotEmpty()) {
                    ImageCountBadge(
                        imageCount = memo.images.size,
                        modifier = Modifier
                            .align(alignment = Alignment.BottomEnd)
                            .padding(bottom = 4.dp, end = 4.dp)
                    )
                }
            }

            12.WidthBox()

            // Right: Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 4.dp)
            ) {
                // Top Row: Date Label (Left) and Time (Right)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    AppDateLabelWidget(
                        dayText = dayText ?: "19",
                        dayOfWeekText = dayOfWeekText ?: "Wed",
                        monthText = monthText ?: "Aug",
                        dayColor = MaterialTheme.colorScheme.primary,
                        subColor = MaterialTheme.colorScheme.primary,
                        dayFontSize = 24.sp,
                        subFontSize = 10.sp,
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    if (formattedTime.isNotEmpty()) {
                        Text(
                            text = formattedTime,
                            modifier = Modifier.padding(3.dp),
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                // Title
                Text(
                    text = memo.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = AppTheme.colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Clip
                )

                // Description
                Text(
                    text = memo.description,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = AppTheme.colors.textSecondary,
                    lineHeight = 16.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun recentMemoItem(
    memo: MemoModel,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) = RecentMemoItem(memo = memo, modifier = modifier, onClick = onClick)

@Preview(showBackground = true)
@Composable
private fun RecentMemoItemPreview() {
    MemoTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            RecentMemoItem(
                memo = MemoModel(
                    title = "Coffee Date w Ame",
                    description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
                    images = listOf(
                        "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
                        "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
                        "https://images.unsplash.com/photo-1507525428034-b723cf961d3e"
                    ),
                    createdAt = "2025-08-19T10:30:00Z"
                )
            )
        }
    }
}
