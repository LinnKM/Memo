package com.example.memo.shared.presentation.widget

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.memo.core.extension.bounceClick
import com.example.memo.ui.theme.AppTheme

@Composable
fun CircleIconButton(
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int,
    iconSize: Dp = 24.dp,
    containerColor: Color = AppTheme.colors.upperBackground,
    iconColor: Color = AppTheme.colors.iconPrimary,
    onClick: (() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .bounceClick(onClick = onClick)
            .dropShadow(
                shape = CircleShape, shadow = Shadow(
                    radius = 11.4.dp, color = Color.Black.copy(alpha = 0.1f)
                )
            )
            .clip(CircleShape)
            .background(containerColor)
            .padding(6.dp)
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(iconSize),
            tint = iconColor
        )
    }
}