package org.siloserver.silo.common.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

/**
 * The start-up splash of Silo's own apps is a video of Silo's animated logo, which is a Silo brand asset
 * (TRADEMARK.md), so this fork has none. This draws the background and reports completion on the first
 * composition, which opens the callers' splash gate at once; the parameters stay so the callers are unchanged.
 */
@Composable
fun StartupSplashVideo(
    modifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") resizeMode: StartupSplashResizeMode = StartupSplashResizeMode.Fit,
    backgroundColor: Color = Color.Black,
    @Suppress("UNUSED_PARAMETER") minVisibleMillis: Long = 0L,
    @Suppress("UNUSED_PARAMETER") maxVisibleMillis: Long = 0L,
    onPlaybackComplete: () -> Unit = {},
) {
    val currentOnPlaybackComplete = rememberUpdatedState(onPlaybackComplete)
    LaunchedEffect(Unit) { currentOnPlaybackComplete.value() }
    Box(modifier = modifier.fillMaxSize().background(backgroundColor))
}

enum class StartupSplashResizeMode {
    Fit,
    Crop,
}
