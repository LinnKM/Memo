package com.example.memo.feature.home_main.presentation.data.model

import androidx.annotation.DrawableRes
import com.example.memo.R

enum class HomeNavigationItem(
    val label: String,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unSelectedIcon: Int,
) {
    HOME(
        label = "Home",
        selectedIcon = R.drawable.iconsax_ai_homepage_1,
        unSelectedIcon = R.drawable.iconsax_ai_homepage
    ),

    CALENDAR(
        label = "Calendar",
        selectedIcon = R.drawable.iconsax_calendar3_1,
        unSelectedIcon = R.drawable.iconsax_calendar3_3
    ),

    MAP(
        label = "Map",
        selectedIcon = R.drawable.iconsax_map_1,
        // TODO: use the outline map drawable here. This is currently the filled one.
        unSelectedIcon = R.drawable.iconsax_map_1
    ),

    GALLERY(
        label = "Gallery",
        selectedIcon = R.drawable.iconsax_gallery_favorite_1,
        unSelectedIcon = R.drawable.iconsax_gallery_favorite
    ),
}