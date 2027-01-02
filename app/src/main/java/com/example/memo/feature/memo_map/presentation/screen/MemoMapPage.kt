package com.example.memo.feature.memo_map.presentation.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import com.example.memo.R
import com.example.memo.feature.home.presentation.widget.MemoCarouselCard
import com.example.memo.feature.memo.data.model.MemoModel
import com.example.memo.feature.memo.data.model.memoDummy
import com.example.memo.feature.memo_map.presentation.widget.MemoMapPin
import com.example.memo.shared.presentation.widget.CircleIconButton
import com.example.memo.ui.theme.AppTheme
import com.example.memo.ui.theme.GochiHand
import kotlinx.coroutines.launch
import org.maplibre.compose.camera.CameraAnimation
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.CameraUpdate
import org.maplibre.compose.camera.CubicBezier
import org.maplibre.compose.interaction.ClickResult
import org.maplibre.compose.interaction.MapInteractions
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.rememberMapState
import org.maplibre.compose.overlay.MapOverlay
import org.maplibre.compose.overlay.include
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.Position
import kotlin.math.absoluteValue
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun MemoMapPage(
    modifier: Modifier = Modifier,
    memos: List<MemoModel> = memoDummy,
) {
    val mapStyleLight =
        "https://api.maptiler.com/maps/dataviz-v4-light/style.json?key=UgXxVSvmvDGjqCWQsR32"

    val mapStyleDark =
        "https://api.maptiler.com/maps/dataviz-v4-dark/style.json?key=UgXxVSvmvDGjqCWQsR32"

    val currentCenter = remember(memos) {
        if (memos.isNotEmpty()) {
            Position(memos.first().longitude, memos.first().latitude)
        } else {
            Position(96.19175469330354, 16.81883963023851)
        }
    }

    val coroutineScope = rememberCoroutineScope()
    var selectedMemoIndex by remember { mutableStateOf<Int?>(null) }

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { memos.size },
    )

    val mapState = rememberMapState(
        baseStyle = BaseStyle.Uri(mapStyleLight),
        initialCameraPosition = CameraPosition(
            center = currentCenter,
            zoom = 16.0,
        ),
    )

    // Sync swiping pager -> map pin selection & camera position
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }.collect { page ->
            if ((selectedMemoIndex != null) && (selectedMemoIndex != page) && (page in memos.indices)) {
                selectedMemoIndex = page
                val targetMemo = memos[page]
                mapState.animateCamera(
                    CameraUpdate(
                        center = Position(targetMemo.longitude, targetMemo.latitude),
                        zoom = 15.0,
                        focus = TransformOrigin(0.5f, 0.33f)
                    ),
                    animation = CameraAnimation.Ease {
                        duration = 650.milliseconds
                        easing = CubicBezier.EaseInOut
                    },
                )
            }
        }
    }

    Scaffold { paddingValues ->
        Box(modifier = modifier.fillMaxSize()) {
            MaplibreMap(
                modifier = Modifier.fillMaxSize(),
                state = mapState,
                interactions = MapInteractions {
                    onClick { context ->
                        selectedMemoIndex = null
                        ClickResult.Consume
                    }
                },
                overlay = {
                    include(MapOverlay.None)

                    memos.forEachIndexed { index, memo ->
                        key(index) {
                            val isSelected = selectedMemoIndex == index
                            val position = remember(memo.latitude, memo.longitude) {
                                Position(memo.longitude, memo.latitude)
                            }

                            MemoMapPin(
                                images = memo.images,
                                imageCount = memo.images.size,
                                isSelected = isSelected,
                                onClick = {
                                    val willBeSelected = !isSelected
                                    selectedMemoIndex = if (willBeSelected) index else null
                                    if (willBeSelected) {
                                        coroutineScope.launch {
                                            pagerState.scrollToPage(index)
                                        }

                                        coroutineScope.launch {
                                            mapState.animateCamera(
                                                CameraUpdate(
                                                    center = position,
                                                    zoom = 15.0,
                                                    focus = TransformOrigin(0.5f, 0.33f)
                                                ),

                                                animation = CameraAnimation.Ease {
                                                    duration = 650.milliseconds
                                                    easing = CubicBezier.EaseInOut
                                                }
                                            )
                                        }
                                    }
                                },
                                modifier = Modifier.placedAt(
                                    position = position,
                                    alignment = Alignment.BottomCenter,
                                ),
                            )
                        }
                    }
                },
            )

            // Menu Button
            CircleIconButton(
                modifier = Modifier
                    .align(alignment = Alignment.TopEnd)
                    .padding(horizontal = 16.dp)
                    .statusBarsPadding(),
                icon = R.drawable.tabler_icon_menu_2
            )

            // Floating Horizontal Pager appearing with fade animation when a map pin is selected
            AnimatedVisibility(
                visible = selectedMemoIndex != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = paddingValues.calculateBottomPadding() + 108.dp),
            ) {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    // 11% on each side leaves 78% for the center card
                    val sidePadding = maxWidth * 0.11f

                    HorizontalPager(
                        state = pagerState,
                        pageSpacing = 16.dp,
                        contentPadding = PaddingValues(horizontal = sidePadding),
                    ) { page ->
                        Box(
                            modifier = Modifier.graphicsLayer {
                                val offset = (pagerState.currentPage - page) +
                                        pagerState.currentPageOffsetFraction
                                val scale = lerp(1f, 0.82f, offset.absoluteValue.coerceIn(0f, 1f))

                                scaleX = scale
                                scaleY = scale
//                                // Shrink toward the center card so the gap stays even
                                transformOrigin = TransformOrigin(
                                    pivotFractionX = if (offset > 0f) 1f else 0f,
                                    pivotFractionY = 0.5f,
                                )
                            },
                        ) {
                            MemoCarouselCard(memo = memos[page])
                        }
                    }
                }
            }

            // Memo Logo
            Text(
                "Memo",
                fontFamily = GochiHand,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = AppTheme.colorScheme.primary,
                modifier = Modifier
                    .align(alignment = Alignment.BottomStart)
                    .padding(bottom = paddingValues.calculateBottomPadding() + 70.dp)
                    .padding(start = 16.dp)
            )
        }
    }
}
