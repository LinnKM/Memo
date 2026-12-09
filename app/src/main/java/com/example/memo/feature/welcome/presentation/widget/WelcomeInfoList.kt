package com.example.memo.feature.welcome.presentation.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.memo.feature.welcome.data.WelcomeItem
import com.example.memo.ui.theme.AppTheme


@Composable
fun WelcomeInfoList(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(horizontal = 50.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        WelcomeItem.entries.forEachIndexed { index, item ->
            WelcomeInfoItem(item = item)
        }
    }
}

@Composable
private fun WelcomeInfoItem(
    modifier: Modifier = Modifier,
    item: WelcomeItem
) {
    Row(modifier = modifier) {
        Icon(
            painter = painterResource(item.icon),
            contentDescription = null,
            tint = AppTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 6.dp)
                .size(24.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                item.label,
                fontSize = 14.sp,
                fontWeight = FontWeight.W500,
                color = AppTheme.colorScheme.primary
            )

            Text(
                item.desc,
                fontSize = 12.sp,
                fontWeight = FontWeight.W400,
                color = AppTheme.colors.textPrimary
            )
        }
    }
}