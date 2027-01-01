package com.example.memo.core.common.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.dp
import com.example.memo.core.extension.bounceClick
import com.example.memo.ui.theme.AppTheme

@Composable
fun AppButtonWidget(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showShadow: Boolean = false,
    containerColor: Color = AppTheme.colorScheme.primary,
    shape: Shape = CircleShape,
    contentPadding: PaddingValues = PaddingValues(horizontal = 38.dp, vertical = 11.dp),
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .bounceClick(
                enabled = enabled,
                onClick = onClick,
                scaleDown = 0.95f
            )
            .then(
                if (showShadow) {
                    Modifier.dropShadow(
                        shape = shape,
                        shadow = Shadow(
                            radius = 10.dp,
                            color = Color.Black.copy(0.25f),
                        ),
                    )
                } else {
                    Modifier
                }
            )
            .clip(shape = shape)
            .background(color = if (enabled) containerColor else containerColor.copy(alpha = 0.5f))
            .padding(contentPadding),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}
