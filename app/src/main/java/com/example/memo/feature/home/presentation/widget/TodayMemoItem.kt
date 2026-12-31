package com.example.memo.feature.home.presentation.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.MemoTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

internal object MemoDateFormatter {
    private val dateFormats = listOf(
        "yyyy-MM-dd'T'HH:mm:ss.SSSX",
        "yyyy-MM-dd'T'HH:mm:ssX",
        "yyyy-MM-dd'T'HH:mm:ss",
        "yyyy-MM-dd HH:mm:ss",
        "yyyy-MM-dd",
    )

    fun parseCalendar(dateStr: String): Calendar? {
        if (dateStr.isBlank()) return null
        for (pattern in dateFormats) {
            try {
                val sdf = SimpleDateFormat(pattern, Locale.ENGLISH)
                val date = sdf.parse(dateStr)
                if (date != null) {
                    val cal = Calendar.getInstance()
                    cal.time = date
                    return cal
                }
            } catch (_: Exception) {
            }
        }
        return null
    }

    fun formatTime(dateStr: String): String {
        if (dateStr.isBlank()) return ""
        if (dateStr.contains("AM", ignoreCase = true) || dateStr.contains(
                "PM",
                ignoreCase = true
            )
        ) {
            return dateStr
        }
        val cal = parseCalendar(dateStr) ?: return dateStr
        val outputFormat = SimpleDateFormat("hh:mm a", Locale.ENGLISH)
        return outputFormat.format(cal.time)
    }
}

private val cardShape = RoundedCornerShape(18.dp)
private val imageShape = RoundedCornerShape(10.dp)

@Composable
fun TodayMemoItem(
    memo: MemoModel,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val formattedTime = remember(memo.createdAt) {
        MemoDateFormatter.formatTime(memo.createdAt)
    }

    Box(
        modifier = modifier
            .bounceClick(onClick = onClick)
            .softShadow(
                shape = cardShape,
                fillColor = Color.Black.copy(0.1f),
                blurRadius = 10.dp
            )
            .clip(cardShape)
            .background(AppTheme.colors.upperBackground)
            .padding(8.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .clip(imageShape)
                    .background(AppTheme.colors.greyC2Color.copy(alpha = 0.2f))
            ) {
                if (memo.images.isNotEmpty()) {
                    AsyncImage(
                        model = memo.images.first(),
                        contentDescription = memo.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.aspectRatio(2.3f)
                    )
                }

                if (formattedTime.isNotEmpty()) {
                    TimeBadge(
                        formattedTime = formattedTime,
                        modifier = Modifier
                            .align(alignment = Alignment.TopEnd)
                            .padding(top = 5.dp, end = 5.dp)
                    )
                }

                if (memo.images.isNotEmpty()) {
                    ImageCountBadge(
                        imageCount = memo.images.size,
                        modifier = Modifier
                            .align(alignment = Alignment.BottomEnd)
                            .padding(bottom = 4.dp, end = 4.dp)

                    )
                }
            }

            6.HeightBox()

            // Text Content
            Column(
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .padding(bottom = 4.dp)
            ) {
                Text(
                    text = memo.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = AppTheme.colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = memo.description,
                    fontSize = 12.sp,
                    color = AppTheme.colors.textSecondary,
                    fontWeight = FontWeight.Normal,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TodayMemoItemPreview() {
    MemoTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            TodayMemoItem(
                memo = MemoModel(
                    title = "Coffee Date w Ame",
                    description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
                    images = listOf("https://images.unsplash.com/photo-1507525428034-b723cf961d3e"),
                    createdAt = "10:30 AM"
                )
            )
        }
    }
}
