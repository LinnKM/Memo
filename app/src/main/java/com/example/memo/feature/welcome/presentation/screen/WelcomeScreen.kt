package com.example.memo.feature.welcome.presentation.screen

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.example.memo.R
import com.example.memo.core.common.widget.AppButtonWidget
import com.example.memo.core.extension.HeightBox
import com.example.memo.feature.welcome.presentation.widget.WelcomeInfoList
import com.example.memo.feature.welcome.presentation.widget.WelcomeLogoWidget
import com.example.memo.ui.theme.AppTheme

@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    viewModel: WelcomeViewModel = hiltViewModel(),
    onNavigateToHome: () -> Unit,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AppTheme.colors.background,
    ) { paddingValues ->
        BoxWithConstraints {
            val bannerImageHeight = maxHeight * 0.35f

            Column(
                modifier = Modifier.padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = R.raw.welcome_banner_image,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(bannerImageHeight)
                        .graphicsLayer {
                            translationY = -40.dp.toPx()
                            scaleX = 1.4f
                            scaleY = 1.4f
                        }
                )

                28.HeightBox()

                WelcomeLogoWidget()

                Spacer(modifier = Modifier.weight(1f))

                WelcomeInfoList(modifier = Modifier)

                Spacer(modifier = Modifier.weight(1f))

                AppButtonWidget(
                    modifier = Modifier.padding(bottom = 16.dp),
                    onClick = {
                        viewModel.onGetStartedClicked(onNavigateToHome)
                    },
                ) {
                    Text(
                        text = "Lets started",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.W600,
                        color = Color.White
                    )
                }
            }
        }
    }
}
