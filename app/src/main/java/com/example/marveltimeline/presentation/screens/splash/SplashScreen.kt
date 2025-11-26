package com.example.marveltimeline.presentation.screens.splash

import androidx.annotation.OptIn
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.marvelapp.timeline.R
import kotlinx.coroutines.delay
import androidx.core.net.toUri
import androidx.media3.common.util.UnstableApi
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView

@OptIn(UnstableApi::class)
@Composable
fun SplashScreen(
    onNavigateToMenu: () -> Unit
) {
    val context = LocalContext.current
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val videoUri = "android.resource://${context.packageName}/${R.raw.intro_marvel}".toUri()
            val mediaItem = MediaItem.fromUri(videoUri)
            setMediaItem(mediaItem)
            repeatMode = Player.REPEAT_MODE_OFF
            playWhenReady = true
            volume = 0f
            prepare()
        }
    }

    var startBlur by remember { mutableStateOf(false) }
    val blurAnim by animateFloatAsState(
        targetValue = if (startBlur) 20f else 0f,
        animationSpec = tween(durationMillis = 1000),
        label = "blur_animation"
    )

    DisposableEffect(Unit) {
        onDispose { exoPlayer.release() }
    }

    // Monitorear el progreso del vídeo
    LaunchedEffect(key1 = true) {
        while (true) {
            if (exoPlayer.playbackState == Player.STATE_READY || exoPlayer.isPlaying) {
                val duration = exoPlayer.duration
                val currentPosition = exoPlayer.currentPosition

                // Si la duración es válida y quedan menos de 1 segundo
                if (duration > 0) {
                    val timeLeft = duration - currentPosition
                    if (timeLeft <= 1000 && !startBlur) {
                        startBlur = true
                        break // Salir del bucle
                    }
                }
            }

            if (exoPlayer.playbackState == Player.STATE_ENDED) {
                if (!startBlur) {
                    startBlur = true
                }
                break
            }

            delay(100)
        }
    }

    LaunchedEffect(key1 = startBlur) {
        if (startBlur) {
            delay(1000) // Espera a que termine la animación de blur
            onNavigateToMenu()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = exoPlayer
                    useController = false
                    resizeMode = AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // Capa de difuminado animada
        if (startBlur) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = blurAnim * 0.95f }
                    .background(Color.Black.copy(alpha = blurAnim / 25f))
            )
        }
    }
}
