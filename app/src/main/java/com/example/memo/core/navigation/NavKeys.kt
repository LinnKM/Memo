package com.example.memo.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// Root-level Navigation Keys
@Serializable
data object SplashPage : NavKey

@Serializable
data object WelcomePage : NavKey

@Serializable
data object HomePage : NavKey

@Serializable
data object SettingsPage : NavKey

// Bottom Navigation Tab Keys
sealed interface HomeTab : NavKey {
    @Serializable
    data object MemoList : HomeTab

    @Serializable
    data object MemoGallery : HomeTab

    @Serializable
    data object MemoMap : HomeTab

    @Serializable
    data object MemoCalendar : HomeTab
}

// Inner nested screen key
@Serializable
data class MemoDetail(val memoId: String) : NavKey
