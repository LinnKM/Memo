package com.example.memo.shared.presentation.widget

import android.os.Build
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.OdibeeSans
import java.text.SimpleDateFormat
import java.time.Instant
import java.util.Calendar
import java.util.Locale

@Composable
fun AppDateLabelWidget(
    modifier: Modifier = Modifier,
    currentDate: Instant? = null,
    dayText: String? = null,
    dayOfWeekText: String? = null,
    monthText: String? = null,
    dayColor: Color = MaterialTheme.colorScheme.primary,
    subColor: Color = AppTheme.colors.textSecondary,
    dayFontSize: TextUnit = 36.sp,
    subFontSize: TextUnit = 16.sp,
) {
    val (dText, dowText, mText) = remember(currentDate, dayText, dayOfWeekText, monthText) {
        if (dayText != null && dayOfWeekText != null && monthText != null) {
            Triple(dayText, dayOfWeekText, monthText)
        } else {
            val cal = Calendar.getInstance()
            if (currentDate != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                cal.timeInMillis = currentDate.toEpochMilli()
            }
            Triple(
                cal.get(Calendar.DAY_OF_MONTH).toString(),
                SimpleDateFormat("EEE", Locale.ENGLISH).format(cal.time),
                SimpleDateFormat("MMM", Locale.ENGLISH).format(cal.time)
            )
        }
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = dText,
            fontSize = dayFontSize,
            lineHeight = 1.sp,
            fontFamily = OdibeeSans,
            color = dayColor,
        )

        Column {
            Text(
                text = dowText,
                fontSize = subFontSize,
                lineHeight = 1.sp,
                fontFamily = OdibeeSans,
                color = subColor
            )

            Text(
                text = mText,
                fontSize = subFontSize,
                lineHeight = (subFontSize.value * 0.35).sp,
                fontFamily = OdibeeSans,
                color = subColor
            )
        }
    }
}
