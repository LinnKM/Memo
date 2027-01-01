package com.example.memo.feature.home_main.presentation.widget

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.atan2
import kotlin.math.sqrt

class NotchedNavShape(
    val fabSize: Dp,
    val fabGap: Dp,
    val fabOverlapRatio: Float,
    val cornerRadius: Dp,
    val shoulderRadius: Dp,
) : Shape {

    /**
     * Returns the open Path for the top contour of the navigation bar,
     * including the top-left rounded corner, left shoulder, center notch arc,
     * right shoulder, and top-right rounded corner.
     */
    fun getTopContourPath(size: Size, density: Density): Path {
        val fabSizePx = with(density) { fabSize.toPx() }
        val corner = with(density) { cornerRadius.toPx() }
        val shoulder = with(density) { shoulderRadius.toPx() }
        val notchRadius = fabSizePx / 2f + with(density) { fabGap.toPx() }

        val cx = size.width / 2f
        // FAB center relative to the bar's top edge (negative = above it)
        val cy = fabSizePx * (fabOverlapRatio - 0.5f)

        // Horizontal distance from the center to each shoulder circle's center,
        // chosen so the shoulder touches both the top edge and the notch circle
        val dy = shoulder - cy
        val dx = sqrt((notchRadius + shoulder) * (notchRadius + shoulder) - dy * dy)
        val angle = Math.toDegrees(atan2(dy, dx).toDouble()).toFloat()

        return Path().apply {
            moveTo(0f, corner)
            arcTo(Rect(0f, 0f, corner * 2, corner * 2), 180f, 90f, false)

            // Left shoulder
            arcTo(
                Rect(cx - dx - shoulder, 0f, cx - dx + shoulder, shoulder * 2),
                -90f, 90f - angle, false
            )
            // Notch
            arcTo(
                Rect(cx - notchRadius, cy - notchRadius, cx + notchRadius, cy + notchRadius),
                180f - angle, -(180f - 2 * angle), false
            )
            // Right shoulder
            arcTo(
                Rect(cx + dx - shoulder, 0f, cx + dx + shoulder, shoulder * 2),
                180f + angle, 90f - angle, false
            )

            arcTo(Rect(size.width - corner * 2, 0f, size.width, corner * 2), 270f, 90f, false)
        }
    }

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = getTopContourPath(size, density).apply {
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        return Outline.Generic(path)
    }
}
