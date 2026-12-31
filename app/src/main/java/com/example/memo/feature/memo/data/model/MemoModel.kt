package com.example.memo.feature.memo.data.model

import com.example.memo.feature.home.presentation.widget.RecentMemoItem
import java.time.Instant

data class MemoModel(
    val title: String,
    val description: String,
    val images: List<String>,
    val createdAt: String, // iso string
)

val memoDummy = listOf(
    MemoModel(
        title = "Coffee Date w Ame",
        description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e"
        ),
        createdAt = "2026-12-29T10:30:00Z"
    ),

    MemoModel(
        title = "Coffee Date w Ame",
        description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e"
        ),
        createdAt = "2026-12-29T10:30:00Z"
    ),

    MemoModel(
        title = "Coffee Date w Ame",
        description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e"
        ),
        createdAt = "2026-12-29T10:30:00Z"
    ),

    MemoModel(
        title = "Coffee Date w Ame",
        description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e"
        ),
        createdAt = "2026-12-29T10:30:00Z"
    )
)
