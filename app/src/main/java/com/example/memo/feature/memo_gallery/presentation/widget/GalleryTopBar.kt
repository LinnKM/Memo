package com.example.memo.feature.memo_gallery.presentation.widget

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.memo.R
import com.example.memo.shared.presentation.widget.CircleIconButton

@Composable
fun GalleryTopBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        CircleIconButton(
            icon = R.drawable.tabler_icon_menu_2,
            onClick = {}
        )
    }
}