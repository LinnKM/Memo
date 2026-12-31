package com.example.memo.feature.memo_map.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.rememberMapState
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.Position

@Composable
fun MemoMapPage(
    modifier: Modifier = Modifier
) {
    val mapStyleDark =
        "https://api.maptiler.com/maps/dataviz-v4-dark/style.json?key=UgXxVSvmvDGjqCWQsR32"
    val mapStyleLight =
        "https://api.maptiler.com/maps/dataviz-v4-light/style.json?key=UgXxVSvmvDGjqCWQsR32"

    MaplibreMap(
        modifier = modifier,
        state = rememberMapState(
            baseStyle = BaseStyle.Uri(mapStyleDark),
            initialCameraPosition = CameraPosition(
                center = Position(96.19175469330354, 16.81883963023851),
                zoom = 16.0
            )
        )
    )
}