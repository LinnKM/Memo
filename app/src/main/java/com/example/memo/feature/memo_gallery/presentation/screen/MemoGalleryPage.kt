package com.example.memo.feature.memo_gallery.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.memo.R
import com.example.memo.shared.presentation.widget.CircleIconButton
import com.example.memo.ui.theme.AppTheme

data class GalleryItem(
    val id: String,
    val imageUrl: String,
    val aspectRatio: Float
)

@Composable
fun MemoGalleryPage(modifier: Modifier = Modifier) {
    val dummyItems = remember {
        listOf(
            GalleryItem("1", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e", 0.75f),
            GalleryItem("2", "https://images.unsplash.com/photo-1519681393784-d120267933ba", 1.33f),
            GalleryItem("3", "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05", 0.67f),
            GalleryItem("4", "https://images.unsplash.com/photo-1506744038136-46273834b3fb", 1.0f),
            GalleryItem("5", "https://images.unsplash.com/photo-1511765224389-37f0e77cf0eb", 1.25f),
            GalleryItem("6", "https://images.unsplash.com/photo-1433086966358-54859d0ed716", 0.75f),
            GalleryItem("7", "https://images.unsplash.com/photo-1469474968028-56623f02e42e", 1.5f),
            GalleryItem("8", "https://images.unsplash.com/photo-1441974231531-c6227db76b6e", 0.67f),
            GalleryItem("9", "https://images.unsplash.com/photo-1472214103451-9374bd1c798e", 1.0f),
            GalleryItem("10", "https://images.unsplash.com/photo-1426604966848-d7adac402bff", 0.8f),
            GalleryItem(
                "11",
                "https://images.unsplash.com/photo-1447752875215-b2761acb3c5d",
                1.33f
            ),
            GalleryItem("12", "https://images.unsplash.com/photo-1501785888041-af3ef285b470", 0.7f),
            GalleryItem("13", "https://images.unsplash.com/photo-1470252649378-9c29740c9fa8", 1.0f),
            GalleryItem("14", "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee", 1.4f),
            GalleryItem("15", "https://images.unsplash.com/photo-1497436072909-60f360e1d4b1", 0.67f)
        )
    }

    Scaffold(
        modifier = modifier,
        containerColor = AppTheme.colorScheme.background,
        topBar = {

        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                verticalItemSpacing = 8.dp,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(
                    start = 12.dp,
                    end = 12.dp,
                    top = paddingValues.calculateTopPadding() + 16.dp,
                    bottom = paddingValues.calculateBottomPadding() + 120.dp
                ),
                modifier = Modifier.fillMaxSize()
            ) {
                items(
                    items = dummyItems,
                    key = { item -> item.id }
                ) { item ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(item.aspectRatio)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        AsyncImage(
                            model = item.imageUrl,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }

            CircleIconButton(
                modifier = Modifier
                    .align(alignment = Alignment.TopEnd)
                    .padding(horizontal = 16.dp)
                    .statusBarsPadding(),
                icon = R.drawable.tabler_icon_menu_2
            )
        }
    }
}

