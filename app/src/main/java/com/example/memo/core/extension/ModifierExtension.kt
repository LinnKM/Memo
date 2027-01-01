package com.example.memo.core.extension

import android.graphics.Paint
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.memo.feature.home_main.presentation.widget.NotchedNavShape

fun Modifier.bounceClick(
    scaleDown: Float = 0.92f,
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
): Modifier = composed {
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) scaleDown else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "bounceScale"
    )

    this
        // Use graphicsLayer lambda to avoid triggering recompositions during animation
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .pointerInput(enabled) {
            if (!enabled) return@pointerInput
            detectTapGestures(
                onPress = {
                    isPressed = true
                    val released = tryAwaitRelease()
                    isPressed = false
                    if (released && enabled) {
                        onClick?.invoke()
                    }
                }
            )
        }
}

fun Modifier.softShadow(
    shape: Shape,
    fillColor: Color,
    shadowColor: Color = Color.Black.copy(alpha = 0.1f),
    blurRadius: Dp = 17.dp,
): Modifier = drawWithCache {
    val path = Path()
        .apply { addOutline(shape.createOutline(size, layoutDirection, this@drawWithCache)) }
        .asAndroidPath()

    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = fillColor.toArgb()
        setShadowLayer(blurRadius.toPx(), 0f, -1f, shadowColor.toArgb())
    }

    onDrawBehind {
        drawIntoCanvas { it.nativeCanvas.drawPath(path, paint) }
    }
}

fun Modifier.navBarTopBorder(
    shape: NotchedNavShape,
    color: Color,
    width: Dp = 1.dp
): Modifier = drawWithCache {
    val topContourPath = shape.getTopContourPath(size, this)
    val strokeWidthPx = width.toPx()

    onDrawWithContent {
        drawContent()
        if (color != Color.Transparent && color != Color.Unspecified && strokeWidthPx > 0f) {
            drawPath(
                path = topContourPath,
                color = color,
                style = Stroke(
                    width = strokeWidthPx,
                    cap = StrokeCap.Round
                )
            )
        }
    }
}