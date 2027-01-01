package com.example.memo.shared.presentation.widget

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.memo.R
import com.example.memo.core.extension.HeightBox
import com.example.memo.core.extension.bounceClick
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.MemoTheme

@Composable
fun LabelInfoWidget(
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int? = null,
    iconSize: Dp = 64.dp,
    iconTint: Color = MaterialTheme.colorScheme.primary,
    title: String = "",
    description: String = "",
    actionLabel: String? = null,
    titleStyle: TextStyle = AppTheme.typography.titleLarge.copy(
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = AppTheme.colors.textPrimary,
    ),
    descriptionStyle: TextStyle = AppTheme.typography.bodyMedium.copy(
        fontSize = 12.sp,
        color = AppTheme.colors.textSecondary,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Center
    ),
    actionLabelStyle: TextStyle = AppTheme.typography.titleMedium.copy(
        color = AppTheme.colorScheme.primary,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Center,
        fontSize = 12.sp
    ),
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(bottom = 16.dp)
) {
    val isClickableOnRoot = (onClick != null) && actionLabel.isNullOrEmpty()

    Column(
        modifier = modifier
            .then(
                if (isClickableOnRoot) {
                    Modifier.bounceClick(onClick = onClick)
                } else {
                    Modifier
                }
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (icon != null) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = title.ifEmpty { null },
                tint = iconTint,
                modifier = Modifier.size(iconSize)
                    .padding(contentPadding),
            )
        }

        if (title.isNotEmpty()) {
            Text(
                text = title,
                style = titleStyle,
            )

            4.HeightBox()
        }

        if (description.isNotEmpty()) {
            Text(
                text = description,
                style = descriptionStyle,
            )

            8.HeightBox()
        }

        if (!actionLabel.isNullOrEmpty()) {
            Text(
                text = actionLabel,
                style = actionLabelStyle,
                modifier = if (onClick != null) {
                    Modifier.bounceClick(onClick = onClick)
                } else {
                    Modifier
                },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LabelInfoWidgetPreview() {
    MemoTheme {
        LabelInfoWidget(
            icon = R.drawable.iconsax_folder,
            iconTint = MaterialTheme.colorScheme.primary,
            iconSize = 64.dp,
            title = "Your story begins here",
            description = "Every unforgettable story starts with a single moment.\nCreate your first memory today.",
            actionLabel = "Tap + to create one",
            onClick = {},
        )
    }
}
