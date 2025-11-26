package com.example.marveltimeline.presentation.screens.guide

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuideScreen(onNavigateBack: () -> Unit) {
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
            item {
                InstructionsCard()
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
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = BorderStroke(1.dp, Color(0xFFEC1D24))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Título
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "📖",
                    fontSize = 24.sp
                )
                Text(
                    "INSTRUCCIONES",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFEC1D24)
                )
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 4.dp),
                thickness = 1.dp,
                color = Color(0xFFEC1D24)
            )

            // Sección 1: Descripción General
            InstructionSection(
                title = "📺 Descripción General",
                content = "Este documento recopila todos los productos del Universo Cinematográfico de Marvel (UCM) ordenados siguiendo una estructura cronológica con el objetivo de proponer un orden de visionado óptimo para disfrutarlo.\n\nEl orden se estructura en Maratones e Interludios. Los Maratones contienen visionados continuados de productos relacionados, mientras que los Interludios incluyen productos a ver antes del próximo Maratón."
            )

            // Sección 2: Sagas
            InstructionSection(
                title = "⚔️ Las Dos Sagas",
                content = "La guía diferencia entre:\n\n• Saga del Infinito: Productos de Marvel Studios desde Iron Man (2008)\n• Saga del Multiverso: Continuación del universo MCU\n\nAlgunos productos lanzados durante la Saga del Multiverso se clasifican como Epílogos del Infinito al considerarse más bien cierre de esa etapa que parte de la nueva trama."
            )

            // Sección 3: Contenido Adicional
            InstructionSection(
                title = "🎬 Contenido Adicional",
                content = "Además de los productos centrales (Marvel Studios), se incluyen:\n\n• Agente Carter\n• Agentes de SHIELD\n\nAmbas series están conectadas al UCM pero no son parte central de la línea de tiempo principal."
            )

            // Sección 4: Gemas del Infinito
            InstructionSection(
                title = "💎 Gemas del Infinito",
                content = "En la Saga del Infinito se indican las apariciones de las 6 Gemas del Infinito:\n\n• Gema del Espacio\n• Gema de la Mente\n• Gema de la Realidad\n• Gema del Tiempo\n• Gema del Poder\n• Gema del Alma"
            )

            // Sección 5: Conexiones Multiverso
            InstructionSection(
                title = "🌀 Conexiones del Multiverso",
                content = "Se señala la conexión entre productos del UCM y otros universos:\n\n• Series Defenders (Marvel Television/Netflix)\n• Películas relacionadas con el multiverso\n\nEstos conectan eventos específicos en la Saga del Multiverso."
            )

            // Sección 6: Productos Sin Clasificar
            InstructionSection(
                title = "⚠️ Productos Sin Relación Central",
                content = "Se incluyen productos oficiales del UCM estrenados durante la Saga del Multiverso que, por el momento, no se han relacionado directamente con la trama central de esta saga."
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "💡 Tip: Usa la Guía de Visionado para seguir el orden recomendado paso a paso",
                fontSize = 12.sp,
                color = Color(0xFFFFD700),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF2A2A2A), RoundedCornerShape(4.dp))
                    .padding(12.dp)
            )
        }
    }
}

@Composable
fun InstructionSection(
    title: String,
    content: String
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFEC1D24)
        )

        Text(
            content,
            fontSize = 12.sp,
            color = Color(0xFFE0E0E0),
            lineHeight = 18.sp,
            textAlign = TextAlign.Justify
        )
    }
}