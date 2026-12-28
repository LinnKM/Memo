package com.example.memo.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color


@Immutable
data class AppColor(
    val background: Color,

    val textPrimary: Color,
    val textThird: Color,

    val iconPrimary: Color,

    val greyC2Color: Color,

    val navBarBorderColor: Color,
)

val LightAppColor = AppColor(
    background = Color(0xFFFFFFFF),

    textPrimary = Color(0xFF212121),
    textThird = Color(0xFF989898),

    iconPrimary = Color(0xFF212121),

    greyC2Color = Color(0xFFC2C2C2),

    navBarBorderColor = Color(0x00000000)
)

val DarkAppColor = AppColor(
    background = Color(0xFF161113),

    textPrimary = Color(0xFFEEEEEE),
    textThird = Color(0xFF7A7A7A),

    iconPrimary = Color(0xFFEEEEEE),

    greyC2Color = Color(0xFF424242),

    navBarBorderColor = Color(0xFF424242)
)