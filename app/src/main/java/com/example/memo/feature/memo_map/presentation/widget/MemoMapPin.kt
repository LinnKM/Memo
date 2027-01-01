package com.example.memo.feature.memo_map.presentation.widget

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import coil3.compose.AsyncImage
import com.example.memo.core.extension.bounceClick
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.MemoTheme

// Measurements taken from the Figma export (36.dp pin)
private val RingWidth = 2.dp
private val ScrimInset = 1.dp
private val PointerWidth = 10.dp
private val PointerHeight = 9.dp
private val PointerCornerRadius = 1.5.dp
private val PointerGap = 2.dp
private val OvalWidth = 29.dp
private val OvalHeight = 9.dp
private val OvalOverlap = 4.dp // how far the pointer tip sits inside the oval
private val pointerColor: Color
    @Composable
    get() = AppTheme.colors.iconPrimary

// Long, soft deceleration with no overshoot
private val EnterEasing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)
private val ExitEasing = CubicBezierEasing(0.4f, 0f, 0.2f, 1f)
private const val EnterMillis = 900
private const val ExitMillis = 500

@Composable
fun MemoMapPin(
    images: List<String>,
    imageCount: Int,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    pinSize: Dp = 36.dp,
    onClick: (() -> Unit)? = null,
) {
    val pointerColor = pointerColor

    val transition = updateTransition(targetState = isSelected, label = "pinSelection")

    val ovalProgress = transition.animateFloat(
        transitionSpec = {
            if (targetState) {
                tween(durationMillis = EnterMillis, easing = EnterEasing)
            } else {
                tween(durationMillis = ExitMillis, easing = ExitEasing)
            }
        },
        label = "ovalProgress",
    ) { selected -> if (selected) 1f else 0f }

    val ovalAlpha = transition.animateFloat(
        transitionSpec = {
            tween(durationMillis = if (targetState) 450 else 300, easing = ExitEasing)
        },
        label = "ovalAlpha",
    ) { selected -> if (selected) 1f else 0f }

    val overlayText = remember(imageCount) {
        when {
            imageCount > 1 -> "${imageCount - 1}+"
            else -> null
        }
    }

    val primaryColor = MaterialTheme.colorScheme.primary
    val pointerTop = pinSize + PointerGap
    val ovalTop = pointerTop + PointerHeight - OvalOverlap

    Box(
        modifier = modifier.size(
            width = maxOf(pinSize, OvalWidth),
            height = ovalTop + OvalHeight,
        ),
        contentAlignment = Alignment.TopCenter,
    ) {
        // Selection oval: drawn first so the pointer stays on top of it
        Canvas(
            modifier = Modifier
                .offset(y = ovalTop)
                .size(width = OvalWidth, height = OvalHeight)
                .graphicsLayer {
                    val scale = lerp(0.35f, 1f, ovalProgress.value)
                    scaleX = scale
                    scaleY = scale
                    alpha = ovalAlpha.value
                },
        ) {
            val strokeWidth = 1.dp.toPx()
            val topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f)
            val ovalSize = Size(size.width - strokeWidth, size.height - strokeWidth)

            drawOval(color = primaryColor.copy(alpha = 0.5f), topLeft = topLeft, size = ovalSize)
            drawOval(
                color = primaryColor,
                topLeft = topLeft,
                size = ovalSize,
                style = Stroke(width = strokeWidth),
            )
        }

        // Rounded downward pointer
        Canvas(
            modifier = Modifier
                .offset(y = pointerTop)
                .size(width = PointerWidth, height = PointerHeight),
        ) {
            val radius = PointerCornerRadius.toPx()
            val path = Path().apply {
                moveTo(radius, radius)
                lineTo(size.width - radius, radius)
                lineTo(size.width / 2f, size.height - radius)
                close()
            }
            drawPath(path = path, color = pointerColor)
            drawPath(
                path = path,
                color = pointerColor,
                style = Stroke(width = radius * 2f, join = StrokeJoin.Round),
            )
        }

        // Photo circle
        Box(
            modifier = Modifier
                .size(pinSize)
                .bounceClick(onClick = onClick),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            ) {
                if (images.isNotEmpty()) {
                    AsyncImage(
                        model = images.first(),
                        contentDescription = "Memo Pin Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }

            // Ring
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(width = RingWidth, color = primaryColor, shape = CircleShape),
            )

            // Scrim covers the photo and the inner half of the ring, as in Figma
            if (overlayText != null) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(ScrimInset)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = overlayText,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

// Run in Interactive Mode and tap the circle to see the animation
@Preview(showBackground = true)
@Composable
private fun MemoMapPinAnimationPreview() {
    var isSelected by remember { mutableStateOf(false) }

    MemoTheme {
        MemoMapPin(
            images = emptyList(),
            imageCount = 2,
            isSelected = isSelected,
            modifier = Modifier.padding(16.dp),
            onClick = { isSelected = !isSelected },
        )
    }
}