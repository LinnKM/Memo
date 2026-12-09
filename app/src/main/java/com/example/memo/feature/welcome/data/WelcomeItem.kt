package com.example.memo.feature.welcome.data

import androidx.annotation.DrawableRes
import com.example.memo.R

enum class WelcomeItem(
    @DrawableRes val icon: Int,
    val label: String,
    val desc: String,
) {
    Record(
        icon = R.drawable.iconsax_ai_record_video,
        label = "Save more than photos",
        desc = "Turn every picture into a story with notes and memories."
    ),

    Calendar(
        icon = R.drawable.iconsax_calendar3,
        label = "Relive Every Moment",
        desc = "Browse memories by timeline, calendar, or location."
    ),

    Love(
        icon = R.drawable.iconsax_heart_circle,
        label = "Keep Memories Forever",
        desc = "Your favorite moments stay organized in one beautiful place."
    )
}