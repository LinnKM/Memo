package com.example.memo.feature.home_main.presentation.widget

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.memo.R
import com.example.memo.core.extension.HeightBox
import com.example.memo.core.extension.WidthBox
import com.example.memo.core.extension.bounceClick
import com.example.memo.core.extension.navBarTopBorder
import com.example.memo.core.extension.softShadow
import com.example.memo.feature.home_main.presentation.data.model.HomeNavigationItem
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.MemoTheme

@Composable
fun CustomNavigationBar(
    modifier: Modifier = Modifier,
    selectedTab: HomeNavigationItem = HomeNavigationItem.HOME,
    onClick: (HomeNavigationItem) -> Unit = {},
    onFabClick: () -> Unit = {},
    fabOverlapRatio: Float = 0.43f,
    fabSize: Dp = 63.dp,
    fabGap: Dp = 7.dp,
    cornerRadius: Dp = 12.dp,
    shoulderRadius: Dp = 16.dp,
    borderColor: Color = AppTheme.colors.navBarBorderColor,
    borderWidth: Dp = 1.dp,
    containerColor: Color = AppTheme.colors.background,
    fabColor: Color = MaterialTheme.colorScheme.primary,
    fabOuterRingColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
) {
    val clampedRatio = fabOverlapRatio.coerceIn(0f, 1f)

    // Part of the FAB that sticks out above the bar
    val topSpace = fabSize * (1f - clampedRatio)

    val notchShape = remember(fabSize, fabGap, clampedRatio, cornerRadius, shoulderRadius) {
        NotchedNavShape(fabSize, fabGap, clampedRatio, cornerRadius, shoulderRadius)
    }

    // 0 = ring at rest, 1 = ring fully expanded; loops back and forth forever
    val haloProgress = rememberInfiniteTransition(label = "fabHalo").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "fabHaloProgress"
    )

    Box(
        modifier = modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .padding(top = topSpace)
                .fillMaxWidth()
                .softShadow(shape = notchShape, fillColor = containerColor)
                .clip(notchShape)
                .background(color = containerColor, shape = notchShape)
                .navBarTopBorder(shape = notchShape, color = borderColor, width = borderWidth)
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.Top
            ) {
                HomeNavigationItem.entries.forEachIndexed { index, item ->
                    // Room for the notch, between Calendar and Map
                    if (index == 2) 80.WidthBox()

                    val isSelected = item == selectedTab
                    NavigationItem(
                        modifier = Modifier.weight(1f),
                        label = item.label,
                        icon = if (isSelected) item.selectedIcon else item.unSelectedIcon,
                        isSelected = isSelected,
                        onClick = { onClick(item) }
                    )
                }
            }
        }

        // Center FAB
        Box(
            modifier = Modifier
                .size(fabSize)
                .drawBehind {
                    val progress = haloProgress.value
                    drawCircle(
                        color = fabOuterRingColor.copy(
                            alpha = fabOuterRingColor.alpha * (1f - 0.5f * progress)
                        ),
                        radius = size.minDimension / 2f + 2.dp.toPx() * progress
                    )
                }
                .padding(5.dp)
                .bounceClick(onClick = onFabClick)
                .clip(CircleShape)
                .background(fabColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.tabler_icon_plus),
                contentDescription = "Add",
                modifier = Modifier.size(32.dp),
                tint = Color.White
            )
        }
    }
}

@Composable
private fun NavigationItem(
    modifier: Modifier = Modifier,
    label: String,
    @DrawableRes icon: Int,
    isSelected: Boolean = false,
    onClick: () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.bounceClick(onClick = onClick),
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = label,
            modifier = Modifier.size(21.dp),
            tint = if (isSelected) MaterialTheme.colorScheme.primary else AppTheme.colors.greyC2Color
        )

        4.HeightBox()

        Text(
            label,
            fontSize = 9.sp,
            fontWeight = FontWeight.W400,
            color = if (isSelected) MaterialTheme.colorScheme.primary else AppTheme.colors.textThird
        )
    }
}

@Preview(showBackground = true, widthDp = 412)
@Composable
private fun NavigationBarPreview() {
    MemoTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
        ) {
            CustomNavigationBar(
                selectedTab = HomeNavigationItem.GALLERY,
                borderColor = Color(0xFFE5E5E5),
                borderWidth = 1.dp
            )
        }
    }
}
