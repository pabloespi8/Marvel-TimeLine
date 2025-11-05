package com.example.marveltimeline.presentation.screens.guide

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marveltimeline.domain.model.InfinityGem
import com.example.marveltimeline.domain.model.Marathon
import com.example.marveltimeline.domain.model.Saga

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuideScreen( onNavigateBack: () -> Unit) {
    var selectedSaga by remember { mutableStateOf(Saga.INFINITY_SAGA) }
    var expandedMarathon by remember { mutableStateOf<Marathon?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📚 Guía de Visionado UCM") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFB71C1C),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFF121212)),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Instrucciones
            item {
                InstructionsCard()
            }

            // Selector de Saga
            item {
                SagaSelectorCard(selectedSaga) { saga ->
                    selectedSaga = saga
                    expandedMarathon = null
                }
            }

            // Maratones según la saga seleccionada
            if (selectedSaga == Saga.INFINITY_SAGA) {
                items(getInfinitySagaMarathons()) { marathon ->
                    MarathonCard(
                        marathon = marathon,
                        isExpanded = expandedMarathon == marathon,
                        onToggle = {
                            expandedMarathon = if (expandedMarathon == marathon) null else marathon
                        }
                    )
                }
            } else {
                items(getMultiverseSagaMarathons()) { marathon ->
                    MarathonCard(
                        marathon = marathon,
                        isExpanded = expandedMarathon == marathon,
                        onToggle = {
                            expandedMarathon = if (expandedMarathon == marathon) null else marathon
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun InstructionsCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "📖 INSTRUCCIONES",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFEC1D24)
            )
            Text(
                "Este documento recopila todos los productos del Universo Cinematográfico de Marvel (UCM) ordenados siguiendo una estructura cronológica.",
                fontSize = 13.sp,
                color = Color.White,
                lineHeight = 18.sp
            )
            Text(
                "La idea es hacer un visionado lo más continuado posible de los productos en cada Maratón.",
                fontSize = 13.sp,
                color = Color.White,
                lineHeight = 18.sp
            )
            Text(
                "En los Interludios se incluyen los productos que deberían verse antes del próximo Maratón.",
                fontSize = 13.sp,
                color = Color.White,
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun SagaSelectorCard(selectedSaga: Saga, onSagaSelected: (Saga) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "⚡ SELECCIONA UNA SAGA",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFEC1D24)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onSagaSelected(Saga.INFINITY_SAGA) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedSaga == Saga.INFINITY_SAGA)
                            Color(0xFFEC1D24) else Color(0xFF303030)
                    )
                ) {
                    Text("⚔️ Infinito", fontSize = 12.sp)
                }

                Button(
                    onClick = { onSagaSelected(Saga.MULTIVERSE_SAGA) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedSaga == Saga.MULTIVERSE_SAGA)
                            Color(0xFFEC1D24) else Color(0xFF303030)
                    )
                ) {
                    Text("🌌 Multiverso", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun MarathonCard(
    marathon: Marathon,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    val title = getMarathonTitle(marathon)
    val description = getMarathonDescription(marathon)
    val movies = getMoviesForMarathon(marathon)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
        onClick = onToggle
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFEC1D24)
                    )
                    Text(
                        "${movies.size} productos",
                        fontSize = 12.sp,
                        color = Color(0xFFB0B0B0)
                    )
                }
                Text(
                    if (isExpanded) "▼" else "▶",
                    fontSize = 16.sp,
                    color = Color(0xFFEC1D24)
                )
            }

            if (isExpanded) {
                Divider(color = Color(0xFF303030), modifier = Modifier.padding(vertical = 8.dp))

                Text(
                    description,
                    fontSize = 13.sp,
                    color = Color.White,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Lista de películas
                movies.forEach { movie ->
                    MovieItemInGuide(movie)
                }
            }
        }
    }
}

@Composable
fun MovieItemInGuide(movieInfo: Pair<String, List<InfinityGem>>) {
    val (title, gems) = movieInfo

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "• $title",
                fontSize = 12.sp,
                color = Color(0xFFE0E0E0),
                modifier = Modifier.weight(1f)
            )
        }

        // Mostrar gemas si las hay
        if (gems.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                gems.forEach { gem ->
                    GemBadge(gem)
                }
            }
        }
    }
}

@Composable
fun GemBadge(gem: InfinityGem) {
    val color = when (gem) {
        InfinityGem.SPACE_STONE -> Color(0xFF00BFFF)    // Azul
        InfinityGem.MIND_STONE -> Color(0xFFFFD700)     // Amarillo
        InfinityGem.REALITY_STONE -> Color(0xFFFF1493)  // Rosa
        InfinityGem.TIME_STONE -> Color(0xFF32CD32)     // Verde
        InfinityGem.POWER_STONE -> Color(0xFF8B00FF)    // Morado
        InfinityGem.SOUL_STONE -> Color(0xFFFF6347)     // Rojo-Naranja
    }

    val gemName = when (gem) {
        InfinityGem.SPACE_STONE -> "Espacio"
        InfinityGem.MIND_STONE -> "Mente"
        InfinityGem.REALITY_STONE -> "Realidad"
        InfinityGem.TIME_STONE -> "Tiempo"
        InfinityGem.POWER_STONE -> "Poder"
        InfinityGem.SOUL_STONE -> "Alma"
    }

    Surface(
        modifier = Modifier
            .size(width = 60.dp, height = 24.dp),
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.3f)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                gemName,
                fontSize = 10.sp,
                color = color,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ==================== FUNCIONES AUXILIARES ====================

private fun getMarathonTitle(marathon: Marathon): String = when (marathon) {
    Marathon.MARATHON_1_PROLOGUE -> "🎬 Maratón 1: Prólogos del Infinito"
    Marathon.MARATHON_2_INITIATIVE -> "🛡️ Maratón 2: La Iniciativa"
    Marathon.MARATHON_3_SOKOVIA_INCIDENT -> "💥 Maratón 3: El Incidente de Sokovia"
    Marathon.INFINITY_EPILOGUE -> "🌟 Epílogos del Infinito"
    Marathon.MARATHON_5_MULTIVERSE_DANGER -> "🌀 Maratón 5: Peligro Multiverso"
    Marathon.MARATHON_6_WITCHES_MADNESS -> "🔮 Maratón 6: Locura de Brujas"
    Marathon.MARATHON_7_WORLD_PREPARES -> "🌍 Maratón 7: El Mundo se Prepara"
    Marathon.MARATHON_8_MULTIVERSE_EXPLODES -> "💫 Maratón 8: El Multiverso Explota"
    Marathon.ONE_SHOT -> "🎞️ One Shots"
    Marathon.SPECIAL -> "🎄 Especiales"
    Marathon.INTERLUDE -> "🔗 Interludios"
    Marathon.NONE -> "Sin Clasificar"
}

private fun getMarathonDescription(marathon: Marathon): String = when (marathon) {
    Marathon.MARATHON_1_PROLOGUE -> "Los prólogos de los Vengadores y el descubrimiento de las primeras Gemas del Infinito."
    Marathon.MARATHON_2_INITIATIVE -> "La formación de los Vengadores y los nuevos héroes que se unen."
    Marathon.MARATHON_3_SOKOVIA_INCIDENT -> "La batalla de Sokovia y sus consecuencias en el universo."
    Marathon.INFINITY_EPILOGUE -> "Los epílogos de la Saga del Infinito, incluyendo la victoria final."
    Marathon.MARATHON_5_MULTIVERSE_DANGER -> "El comienzo de la amenaza multiversal."
    Marathon.MARATHON_6_WITCHES_MADNESS -> "La locura de Wanda y los viajes al multiverso."
    Marathon.MARATHON_7_WORLD_PREPARES -> "El mundo se prepara para nuevas amenazas."
    Marathon.MARATHON_8_MULTIVERSE_EXPLODES -> "La explosión del multiverso y sus consecuencias."
    Marathon.ONE_SHOT -> "Cortometrajes especiales del UCM."
    Marathon.SPECIAL -> "Especiales y contenido adicional."
    Marathon.INTERLUDE -> "Productos que sirven de puente entre maratones."
    Marathon.NONE -> "Contenido sin clasificar aún."
}

private fun getMoviesForMarathon(marathon: Marathon): List<Pair<String, List<InfinityGem>>> = when (marathon) {
    Marathon.MARATHON_1_PROLOGUE -> listOf(
        "Iron Man" to emptyList(),
        "El Increíble Hulk" to emptyList(),
        "Iron Man 2" to listOf(InfinityGem.POWER_STONE),
        "Thor" to listOf(InfinityGem.SPACE_STONE),
        "Capitán América: El Primer Vengador" to listOf(InfinityGem.SPACE_STONE)
    )
    Marathon.MARATHON_2_INITIATIVE -> listOf(
        "Los Vengadores" to listOf(InfinityGem.SPACE_STONE, InfinityGem.MIND_STONE),
        "Iron Man 3" to emptyList(),
        "Thor: El Mundo Oscuro" to listOf(InfinityGem.REALITY_STONE),
        "Capitán América: El Soldado de Invierno" to emptyList(),
        "Guardianes de la Galaxia" to listOf(InfinityGem.POWER_STONE)
    )
    Marathon.MARATHON_3_SOKOVIA_INCIDENT -> listOf(
        "Vengadores: La Era de Ultrón" to listOf(InfinityGem.MIND_STONE),
        "Ant-Man" to emptyList(),
        "Capitán América: Civil War" to emptyList(),
        "Doctor Strange" to listOf(InfinityGem.TIME_STONE),
        "Black Panther" to emptyList(),
        "Spider-Man: Homecoming" to emptyList(),
        "Thor: Ragnarok" to listOf(InfinityGem.SPACE_STONE),
        "Ant-Man y The Wasp" to emptyList()
    )
    Marathon.INFINITY_EPILOGUE -> listOf(
        "Vengadores: Infinity War" to listOf(
            InfinityGem.POWER_STONE, InfinityGem.SPACE_STONE, InfinityGem.MIND_STONE,
            InfinityGem.REALITY_STONE, InfinityGem.TIME_STONE, InfinityGem.SOUL_STONE
        ),
        "Capitana Marvel" to emptyList(),
        "Vengadores: Endgame" to listOf(
            InfinityGem.POWER_STONE, InfinityGem.SPACE_STONE, InfinityGem.MIND_STONE,
            InfinityGem.REALITY_STONE, InfinityGem.TIME_STONE, InfinityGem.SOUL_STONE
        ),
        "Spider-Man: Far From Home" to emptyList()
    )
    Marathon.MARATHON_5_MULTIVERSE_DANGER -> listOf(
        "Falcon y el Soldado de Invierno" to emptyList(),
        "Shang-Chi" to emptyList(),
        "Eternals" to emptyList()
    )
    Marathon.MARATHON_6_WITCHES_MADNESS -> listOf(
        "WandaVision" to emptyList(),
        "Loki" to emptyList(),
        "What If...?" to emptyList(),
        "Doctor Strange: Multiverse of Madness" to emptyList()
    )
    Marathon.MARATHON_7_WORLD_PREPARES -> listOf(
        "Hawkeye" to emptyList(),
        "Spider-Man: No Way Home" to emptyList(),
        "Thor: Love and Thunder" to emptyList(),
        "Black Panther: Wakanda Forever" to emptyList()
    )
    Marathon.MARATHON_8_MULTIVERSE_EXPLODES -> listOf(
        "Ant-Man y The Wasp: Quantumania" to emptyList(),
        "Guardianes de la Galaxia Vol. 3" to emptyList(),
        "The Marvels" to emptyList(),
        "Deadpool & Wolverine" to emptyList()
    )
    Marathon.ONE_SHOT -> listOf(
        "Agent Carter" to emptyList(),
        "Artículo 47" to emptyList(),
        "Algo divertido ocurrió de camino al Martillo de Thor" to emptyList()
    )
    Marathon.SPECIAL -> listOf(
        "Guardianes de la Galaxia: Especial de Navidad" to emptyList()
    )
    else -> emptyList()
}

private fun getInfinitySagaMarathons(): List<Marathon> = listOf(
    Marathon.MARATHON_1_PROLOGUE,
    Marathon.MARATHON_2_INITIATIVE,
    Marathon.MARATHON_3_SOKOVIA_INCIDENT,
    Marathon.INFINITY_EPILOGUE
)

private fun getMultiverseSagaMarathons(): List<Marathon> = listOf(
    Marathon.MARATHON_5_MULTIVERSE_DANGER,
    Marathon.MARATHON_6_WITCHES_MADNESS,
    Marathon.MARATHON_7_WORLD_PREPARES,
    Marathon.MARATHON_8_MULTIVERSE_EXPLODES,
    Marathon.ONE_SHOT,
    Marathon.SPECIAL
)