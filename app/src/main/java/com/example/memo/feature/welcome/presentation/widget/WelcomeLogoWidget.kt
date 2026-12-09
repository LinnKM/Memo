package com.example.memo.feature.welcome.presentation.widget

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.memo.R
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.GochiHand

@Composable
fun WelcomeLogoWidget(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AsyncImage(
            model = R.raw.app_logo_small,
            contentDescription = null,
            modifier = Modifier.size(56.dp)
        )

        Spacer(modifier = Modifier.height(7.dp))

        Text(
            "Welcome to",
            fontSize = 20.sp,
            fontWeight = FontWeight.W400,
            color = AppTheme.colors.textPrimary
        )

        Text(
            "Memo",
            fontFamily = GochiHand,
            color = AppTheme.colorScheme.primary,
            fontSize = 28.sp,
            fontWeight = FontWeight.W400
        )
    }
}