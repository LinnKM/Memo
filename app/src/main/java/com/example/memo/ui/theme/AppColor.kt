package com.example.memo.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color


@Immutable
data class AppColor(
    val background: Color,
    val upperBackground: Color,

    val textPrimary: Color,
    val textSecondary: Color,
    val textThird: Color,

    val iconPrimary: Color,
    val iconSecondary: Color,
    val iconThird: Color,

    val greyC2Color: Color,

    val navBarBorderColor: Color,
)

val LightAppColor = AppColor(
    background = Color(0xFFFFFFFF),
    upperBackground = Color(0xFFFFFFFF),

    textPrimary = Color(0xFF212121),
    textSecondary = Color(0xFF808080),
    textThird = Color(0xFF989898),

    iconPrimary = Color(0xFF212121),
    iconSecondary = Color(0xFF808080),
    iconThird = Color(0xFF989898),

    greyC2Color = Color(0xFFC2C2C2),

    navBarBorderColor = Color(0x00000000),
)

val DarkAppColor = AppColor(
    background = Color(0xFF161113),
    upperBackground = Color(0xFF231C1E),

    textPrimary = Color(0xFFEEEEEE),
    textSecondary = Color(0xFFA0A0A0),
    textThird = Color(0xFF7A7A7A),

    iconPrimary = Color(0xFFEEEEEE),
    iconSecondary = Color(0xFFA0A0A0),
    iconThird = Color(0xFF7A7A7A),

    greyC2Color = Color(0xFF424242),

    navBarBorderColor = Color(0xFF424242),
)
