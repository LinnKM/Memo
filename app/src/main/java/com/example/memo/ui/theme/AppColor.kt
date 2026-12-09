package com.example.memo.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color


@Immutable
data class AppColor(
    val background: Color,

    val textPrimary: Color,

    val iconPrimary: Color,
)

val LightAppColor = AppColor(
    background = Color(0xFFFFFFFF),

    textPrimary = Color(0xFF212121),

    iconPrimary = Color(0xFF212121),
)

val DarkAppColor = AppColor(
    background = Color(0xFF161113),

    textPrimary = Color(0xFFEEEEEE),

    iconPrimary = Color(0xFFEEEEEE),
)