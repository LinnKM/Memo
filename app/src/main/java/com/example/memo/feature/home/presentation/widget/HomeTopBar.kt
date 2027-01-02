package com.example.memo.feature.home.presentation.widget

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.memo.R
import com.example.memo.shared.presentation.widget.AppDateLabelWidget
import com.example.memo.ui.theme.AppTheme
import java.time.Instant
import java.time.LocalDateTime

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeTopBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = AppTheme.colors.background)
            .padding(horizontal = 16.dp)
            .statusBarsPadding(),
//            .statusBarsPadding(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppDateLabelWidget(
            currentDate = Instant.now()
        )

        Icon(
            painter = painterResource(R.drawable.tabler_icon_menu_2),
            contentDescription = null,
            tint = AppTheme.colors.iconSecondary
        )
    }
}