package com.example.memo.core.extension

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Creates a horizontal [Spacer] with the width of `this` [Int] in dp.
 */
@Composable
fun Int.WidthBox() {
    Spacer(modifier = Modifier.width(this.dp))
}

/**
 * Creates a vertical [Spacer] with the height of `this` [Int] in dp.
 */
@Composable
fun Int.HeightBox() {
    Spacer(modifier = Modifier.height(this.dp))
}

/**
 * Creates a horizontal [Spacer] with the width of `this` [Double] in dp.
 */
@Composable
fun Double.WidthBox() {
    Spacer(modifier = Modifier.width(this.dp))
}

/**
 * Creates a vertical [Spacer] with the height of `this` [Double] in dp.
 */
@Composable
fun Double.HeightBox() {
    Spacer(modifier = Modifier.height(this.dp))
}

/**
 * Creates a horizontal [Spacer] with the width of `this` [Float] in dp.
 */
@Composable
fun Float.WidthBox() {
    Spacer(modifier = Modifier.width(this.dp))
}

/**
 * Creates a vertical [Spacer] with the height of `this` [Float] in dp.
 */
@Composable
fun Float.HeightBox() {
    Spacer(modifier = Modifier.height(this.dp))
}

