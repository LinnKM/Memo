package com.example.memo.feature.memo.data.model

data class MemoModel(
    val title: String,
    val description: String,
    val images: List<String>,
    val createdAt: String, // iso string
    val latitude: Double = 16.81883963023851,
    val longitude: Double = 96.19175469330354,
)

val memoDummy = listOf(
    MemoModel(
        title = "Coffee Date w Ame",
        description = "Great coffee, meaningful conversations, and lots of laughter. Sometimes the simplest moments bring the greatest joy.",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
        ),
        createdAt = "2026-12-29T10:30:00Z",
        latitude = 16.81883963023851 + 0.0010,
        longitude = 96.19175469330354 + 0.0015,
    ),

    MemoModel(
        title = "Beach Sunset Walk",
        description = "Watching the golden hour over the waves. Nature is truly the best artist.",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
        ),
        createdAt = "2026-12-29T10:30:00Z",
        latitude = 16.81883963023851 - 0.0008,
        longitude = 96.19175469330354 - 0.0012,
    ),

    MemoModel(
        title = "Mountain Trek Weekend",
        description = "Exploring new paths and fresh air. A breath of fresh air away from the busy city.",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
        ),
        createdAt = "2026-12-29T10:30:00Z",
        latitude = 16.81883963023851 - 0.0015,
        longitude = 96.19175469330354 + 0.0020,
    ),

    MemoModel(
        title = "City Exploration & Dessert",
        description = "Found a hidden bakery in downtown. Best pastries ever!",
        images = listOf(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e",
        ),
        createdAt = "2026-12-29T10:30:00Z",
        latitude = 16.81883963023851 + 0.0012,
        longitude = 96.19175469330354 - 0.0018,
    ),
)
