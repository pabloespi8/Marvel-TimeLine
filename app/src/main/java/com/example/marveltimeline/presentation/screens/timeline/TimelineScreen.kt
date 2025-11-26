package com.example.marveltimeline.presentation.screens.timeline

import android.app.Activity
import android.content.pm.ActivityInfo
import android.graphics.Paint
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.marveltimeline.domain.model.*
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.max
import com.example.marveltimeline.presentation.screens.timeline.components.LegendDialogScrollable
import com.example.marveltimeline.presentation.screens.timeline.components.LegendRingOutside

private val BackgroundColor = Color(0xFF121212)
private val PanelColor = Color(0xFF1E1E1E)
private val AccentColor = Color(0xFFEC1D24)
private val MutedText = Color(0xFFB0B0B0)

private val SagaColor = Color(0xFFFFD700)      // Dorado - sagas
private val MarathonColor = Color(0xFF00A8E8)  // Azul - Para maratones
private val InterludeColor = Color(0xFF9D4EDD) // Morado - interludios

private val BASE_ITEM_WIDTH = 100.dp         // ← Aumentado sin zoom
private val BASE_ITEM_SPACING = 10.dp        // ← Aumentado sin zoom
private val BASE_CIRCLE_SIZE = 50.dp         // ← Aumentado sin zoom
private val SAGA_BRACKET_HEIGHT = 80.dp
private val MARATHON_BRACKET_HEIGHT = 40.dp
private val GEM_SIZE = 12.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(
    onNavigateToDetails: (Int) -> Unit,
    viewModel: TimelineViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var showLegend by remember { mutableStateOf(false) }

    val context = LocalContext.current
    LaunchedEffect(Unit) {
        val activity = context as? Activity
        activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
    }
    DisposableEffect(Unit) {
        onDispose {
            val activity = context as? Activity
            activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        }
    }

    Box(modifier = Modifier
        .fillMaxSize()
        .background(BackgroundColor)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PanelColor)
                    .padding(vertical = 10.dp, horizontal = 12.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                IconButton(
                    onClick = { showLegend = true },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        Icons.Default.Info,
                        contentDescription = "Leyenda",
                        tint = AccentColor
                    )
                }
            }

            Box(modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)) {
                when (val state = uiState) {
                    is TimelineUiState.Loading -> Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = AccentColor)
                    }
                    is TimelineUiState.Empty -> Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🔍 No se encontraron resultados", color = MutedText)
                    }
                    is TimelineUiState.Error -> Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("❌ ${state.message}", color = AccentColor)
                    }
                    is TimelineUiState.Success -> HorizontalTimelineWithConnectedLine(
                        movies = state.movies.sortedBy { it.id },
                        onMovieClick = onNavigateToDetails
                    )
                }
            }
        }
    }

    if (showLegend) {
        LegendDialogScrollable(onDismiss = { showLegend = false })
    }
}

@Composable
fun HorizontalTimelineWithConnectedLine(
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit
) {
    val scrollState = rememberScrollState()
    val density = LocalDensity.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .horizontalScroll(scrollState)
                        .clipToBounds()
                ) {
                    val totalWidth = remember(movies) {
                        (movies.size * with(density) { BASE_ITEM_WIDTH.toPx() } +
                                (max(0, movies.size - 1) * with(density) { BASE_ITEM_SPACING.toPx() }))
                    }

                    Box(
                        modifier = Modifier
                            .width(with(density) { totalWidth.toDp() })
                            .fillMaxHeight()
                    ) {
                        Canvas(modifier = Modifier.matchParentSize()) {
                            val centerY = size.height / 2f
                            val halfItem = with(density) { BASE_ITEM_WIDTH.toPx() / 2f }
                            val gap = with(density) { BASE_ITEM_SPACING.toPx() }
                            val itemStride = halfItem * 2f + gap

                            // Línea roja central
                            drawLine(
                                color = AccentColor,
                                start = Offset(halfItem, centerY),
                                end = Offset(size.width - halfItem, centerY),
                                strokeWidth = 2.5.dp.toPx(),
                                cap = StrokeCap.Round
                            )

                            // ========== CALCULAR RANGOS ==========
                            val sagaRanges = linkedMapOf<Saga, Pair<Int, Int>>()
                            val marathonRanges = linkedMapOf<Marathon, Pair<Int, Int>>()

                            movies.forEachIndexed { idx, mv ->
                                if (mv.saga != Saga.NONE) {
                                    val current = sagaRanges[mv.saga]
                                    sagaRanges[mv.saga] = if (current == null) idx to idx else current.first to idx
                                }
                                if (mv.marathon != Marathon.NONE) {
                                    val current = marathonRanges[mv.marathon]
                                    marathonRanges[mv.marathon] = if (current == null) idx to idx else current.first to idx
                                }
                            }

                            // ========== LLAVES DE MARATONES ==========
                            val marathonTopY = centerY - MARATHON_BRACKET_HEIGHT.toPx()
                            val marathonControlY = marathonTopY + MARATHON_BRACKET_HEIGHT.toPx()

                            marathonRanges.forEach { (marathon, range) ->
                                val (startIdx, endIdx) = range
                                val leftX = startIdx * itemStride + 4.dp.toPx()
                                val rightX = endIdx * itemStride + itemStride - 4.dp.toPx()

                                val path = Path().apply {
                                    moveTo(leftX, marathonControlY)
                                    cubicTo(leftX, marathonTopY, rightX, marathonTopY, rightX, marathonControlY)
                                }
                                drawPath(
                                    path = path,
                                    color = getMarathonColor(marathon),
                                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                                )

                                drawLine(
                                    color = getMarathonColor(marathon),
                                    start = Offset(leftX, marathonControlY),
                                    end = Offset(leftX, marathonControlY - 4.dp.toPx()),
                                    strokeWidth = 2.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                                drawLine(
                                    color = getMarathonColor(marathon),
                                    start = Offset(rightX, marathonControlY),
                                    end = Offset(rightX, marathonControlY - 4.dp.toPx()),
                                    strokeWidth = 2.dp.toPx(),
                                    cap = StrokeCap.Round
                                )

                                drawContext.canvas.nativeCanvas.apply {
                                    val paint = Paint().apply {
                                        color = getMarathonColor(marathon).toArgb()
                                        textAlign = Paint.Align.CENTER
                                        textSize = 14.sp.toPx()
                                        isFakeBoldText = true
                                    }
                                    drawText(
                                        marathonLabel(marathon),
                                        (leftX + rightX) / 2f,
                                        marathonTopY - 3.dp.toPx(),
                                        paint
                                    )
                                }
                            }

                            // ========== LLAVES DE SAGA ==========
                            val sagaTopY = centerY - MARATHON_BRACKET_HEIGHT.toPx() - SAGA_BRACKET_HEIGHT.toPx()
                            val sagaControlY = sagaTopY + SAGA_BRACKET_HEIGHT.toPx()

                            sagaRanges.forEach { (saga, range) ->
                                val (startIdx, endIdx) = range
                                val leftX = startIdx * itemStride + 4.dp.toPx()
                                val rightX = endIdx * itemStride + itemStride - 4.dp.toPx()

                                val path = Path().apply {
                                    moveTo(leftX, sagaControlY)
                                    cubicTo(leftX, sagaTopY, rightX, sagaTopY, rightX, sagaControlY)
                                }
                                drawPath(
                                    path = path,
                                    color = getSagaColor(saga),
                                    style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                                )

                                drawLine(
                                    color = getSagaColor(saga),
                                    start = Offset(leftX, sagaControlY),
                                    end = Offset(leftX, sagaControlY - 5.dp.toPx()),
                                    strokeWidth = 3.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                                drawLine(
                                    color = getSagaColor(saga),
                                    start = Offset(rightX, sagaControlY),
                                    end = Offset(rightX, sagaControlY - 5.dp.toPx()),
                                    strokeWidth = 3.dp.toPx(),
                                    cap = StrokeCap.Round
                                )

                                drawContext.canvas.nativeCanvas.apply {
                                    val paint = Paint().apply {
                                        color = getSagaColor(saga).toArgb()
                                        textAlign = Paint.Align.CENTER
                                        textSize = 16.sp.toPx()
                                        isFakeBoldText = true
                                    }
                                    drawText(
                                        sagaLabel(saga),
                                        (leftX + rightX) / 2f,
                                        sagaTopY - 2.dp.toPx(),
                                        paint
                                    )
                                }
                            }
                        }

                        // Row de items
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(IntrinsicSize.Min)
                                .padding(top = 150.dp, bottom = 50.dp),
                            horizontalArrangement = Arrangement.spacedBy(BASE_ITEM_SPACING),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            movies.forEach { movie ->
                                TimelineItem(
                                    movie = movie,
                                    onMovieClick = onMovieClick
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TimelineItem(
    movie: Movie,
    onMovieClick: (Int) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(BASE_ITEM_WIDTH)
            .clickable { onMovieClick(movie.id) },
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Gemas
        if (movie.infinityGems.isNotEmpty()) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 2.dp)
            ) {
                movie.infinityGems.forEach { GemDot(it) }
            }
        } else {
            Spacer(modifier = Modifier.height(GEM_SIZE))
        }

        // Box para superponer aro y círculo
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(BASE_CIRCLE_SIZE + 6.dp) // Espacio para el aro
        ) {
            // Aro naranja (si tiene conexiones externas) - FONDO
            if (movie.hasExternalConnections) {
                LegendRingOutside(
                    ringColor = Color(0xFFFF9800), // Naranja
                    itemDiameter = BASE_CIRCLE_SIZE,
                    ringStroke = 3.dp
                )
            }

            // Círculo principal - ENCIMA DEL ARO
            Surface(
                modifier = Modifier.size(BASE_CIRCLE_SIZE),
                shape = CircleShape,
                color = if (movie.alternateUniverse) {
                    Color(0xFF4CAF50) // Verde llamativo (Google Material Green)
                } else {
                    getMediaTypeColor(movie.mediaType)
                },
                shadowElevation = 4.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.Start) {
                        Text(
                            getMediaTypeIcon(movie.mediaType),
                            fontSize = 36.sp
                        )
                        Text(
                            if (movie.alternateUniverse) "🌍" else "#${movie.releaseOrder}",
                            fontSize = if (movie.alternateUniverse) 14.sp else 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(2.dp))
        Text(
            movie.title,
            fontSize = 11.sp,
            color = Color(0xFFE0E0E0),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 6,
            lineHeight = 12.sp
        )
    }
}


@Composable
fun GemDot(gem: InfinityGem) {
    val color = when (gem) {
        InfinityGem.SPACE_STONE -> Color(0xFF00BFFF)
        InfinityGem.MIND_STONE -> Color(0xFFFFD700)
        InfinityGem.REALITY_STONE -> Color(0xFFFF1493)
        InfinityGem.TIME_STONE -> Color(0xFF32CD32)
        InfinityGem.POWER_STONE -> Color(0xFF8B00FF)
        InfinityGem.SOUL_STONE -> Color(0xFFFF6347)
    }
    Box(modifier = Modifier.size(GEM_SIZE).background(color, CircleShape))
}

private fun sagaLabel(s: Saga): String = when (s) {
    Saga.INFINITY_SAGA -> "SAGA DEL INFINITO"
    Saga.MULTIVERSE_SAGA -> "SAGA DEL MULTIVERSO"
    Saga.NONE -> ""
}

private fun marathonLabel(m: Marathon): String = when (m) {
    Marathon.MARATHON_1_PROLOGUE -> "Maratón 1: Prólogos del Infinito"
    Marathon.INTERLUDE_1 -> "Interludio 1"
    Marathon.MARATHON_2_INITIATIVE -> "Maratón 2: La iniciativa Vengadores"
    Marathon.INTERLUDE_2 -> "Interludio 2"
    Marathon.MARATHON_3_SOKOVIA_INCIDENT -> "Maratón 3: El incidente de Sokovia"
    Marathon.INTERLUDE_3 -> "Interludio 3"
    Marathon.MARATHON_4_INFINITY_WARS -> "Maratón 4: Las Guerras del Infinito"
    Marathon.INFINITY_EPILOGUE -> "Epílogos del Infinito"
    Marathon.MARATHON_5_MULTIVERSE_DANGER -> "Maratón 5: Peligro: Multiverso"
    Marathon.INTERLUDE_MULTIVERSE -> "Interludio Multiversal"
    Marathon.MARATHON_6_WITCHES_MADNESS -> "Maratón 6: Locura de Brujas"
    Marathon.INTERLUDE_4 -> "Interludio 4"
    Marathon.MARATHON_7_WORLD_PREPARES -> "Maratón 7: El mundo se prepara"
    Marathon.MARATHON_8_MULTIVERSE_EXPLODES -> "Maratón 8: El Multiverso explota"
    Marathon.ONE_SHOT -> "One Shot"
    Marathon.SPECIAL -> "Especial"
    Marathon.NONE -> ""
}

private fun getSagaColor(s: Saga): Color = when (s) {
    Saga.INFINITY_SAGA -> SagaColor
    Saga.MULTIVERSE_SAGA -> SagaColor
    Saga.NONE -> Color.Transparent
}

private fun getMarathonColor(m: Marathon): Color = when (m) {
    // Todos los maratones principales: AZUL
    Marathon.MARATHON_1_PROLOGUE,
    Marathon.MARATHON_2_INITIATIVE,
    Marathon.MARATHON_3_SOKOVIA_INCIDENT,
    Marathon.MARATHON_4_INFINITY_WARS,
    Marathon.MARATHON_5_MULTIVERSE_DANGER,
    Marathon.MARATHON_6_WITCHES_MADNESS,
    Marathon.MARATHON_7_WORLD_PREPARES,
    Marathon.MARATHON_8_MULTIVERSE_EXPLODES -> MarathonColor

    // Todos los interludios: MORADO
    Marathon.INTERLUDE_1,
    Marathon.INTERLUDE_2,
    Marathon.INTERLUDE_3,
    Marathon.INTERLUDE_MULTIVERSE,
    Marathon.INFINITY_EPILOGUE,
    Marathon.INTERLUDE_4 -> InterludeColor

    // Especiales con su propio color
    Marathon.ONE_SHOT -> Color(0xFFD3D3D3)
    Marathon.SPECIAL -> Color(0xFFFFD700)     // Naranja

    Marathon.NONE -> Color.Transparent
}

private fun getMediaTypeColor(mediaType: MediaType): Color = when (mediaType) {
    MediaType.MOVIE -> Color(0xFFEC1D24)
    MediaType.SERIES -> Color(0xFF00BFFF)
    MediaType.ONE_SHOT -> Color(0xFF8B00FF)
    MediaType.SPECIAL -> Color(0xFFFFD700)
}

private fun getMediaTypeIcon(mediaType: MediaType): String = when (mediaType) {
    MediaType.MOVIE -> "🎬"
    MediaType.SERIES -> "📺"
    MediaType.ONE_SHOT -> "🎞️"
    MediaType.SPECIAL -> "🎄"
}
