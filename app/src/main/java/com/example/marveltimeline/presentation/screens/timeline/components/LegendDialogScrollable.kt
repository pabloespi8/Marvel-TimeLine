package com.example.marveltimeline.presentation.screens.timeline.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LegendDialogScrollable(onDismiss: () -> Unit) {
    val scrollState = rememberScrollState()
    val panelColor = Color(0xFF1E1E1E)
    val accentColor = Color(0xFFEC1D24)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "📖 Leyenda",
                fontWeight = FontWeight.Bold,
                color = accentColor,
                fontSize = 16.sp
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // ========== LÍNEA TEMPORAL ==========
                Text(
                    "Línea del Tiempo",
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    fontSize = 12.sp
                )
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🔴", fontSize = 14.sp)
                    Text("Línea roja: Línea del tiempo", fontSize = 11.sp, color = Color.White)
                }

                Spacer(modifier = Modifier.height(4.dp))

                // ========== TIPOS DE MEDIA ==========
                Text(
                    "Tipos de Media",
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    fontSize = 12.sp
                )
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🎬", fontSize = 14.sp)
                    Text("Película", fontSize = 11.sp, color = Color.White)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("📺", fontSize = 14.sp)
                    Text("Serie", fontSize = 11.sp, color = Color.White)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🎞️", fontSize = 14.sp)
                    Text("One Shot", fontSize = 11.sp, color = Color.White)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🎄", fontSize = 14.sp)
                    Text("Especial", fontSize = 11.sp, color = Color.White)
                }

                Spacer(modifier = Modifier.height(4.dp))

                // ========== TIPOS DE PRODUCTOS ==========
                Text(
                    "Desarrollo Narrativo",
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    fontSize = 12.sp
                )
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LegendRingOutside(ringColor = Color(0xFFFFA500),  14.dp, ringStroke = 2.dp)
                    Text("Conexión con otra franquicia/universo. Abrir para más información.", fontSize = 11.sp, color = Color.White)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LegendCircle(color = Color(0xFF32CD32), size = 14.dp, contentDescription = "Línea temporal alternativa") // verde
                    Text("Productos en otra línea temporal", fontSize = 11.sp, color = Color.White)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // ========== GEMAS DEL INFINITO ==========
                Text(
                    "Primera aparición de una Gema",
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    fontSize = 12.sp
                )

                // Gema del Espacio
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFF00BFFF), CircleShape)
                    )
                    Text("Gema del Espacio", fontSize = 11.sp, color = Color(0xFF00BFFF), fontWeight = FontWeight.Bold)
                }

                // Gema de la Mente
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFFFFD700), CircleShape)
                    )
                    Text("Gema de la Mente", fontSize = 11.sp, color = Color(0xFFFFD700), fontWeight = FontWeight.Bold)
                }

                // Gema de la Realidad
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFFFF1493), CircleShape)
                    )
                    Text("Gema de la Realidad", fontSize = 11.sp, color = Color(0xFFFF1493), fontWeight = FontWeight.Bold)
                }

                // Gema del Tiempo
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFF32CD32), CircleShape)
                    )
                    Text("Gema del Tiempo", fontSize = 11.sp, color = Color(0xFF32CD32), fontWeight = FontWeight.Bold)
                }

                // Gema del Poder
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFF8B00FF), CircleShape)
                    )
                    Text("Gema del Poder", fontSize = 11.sp, color = Color(0xFF8B00FF), fontWeight = FontWeight.Bold)
                }

                // Gema del Alma
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Color(0xFFFF6347), CircleShape)
                    )
                    Text("Gema del Alma", fontSize = 11.sp, color = Color(0xFFFF6347), fontWeight = FontWeight.Bold)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = accentColor)
            ) {
                Text("Cerrar", color = Color.White, fontSize = 12.sp)
            }
        },
        containerColor = panelColor,
        textContentColor = Color.White
    )
}

@Composable
fun LegendCircle(
    color: Color,
    size: Dp = 12.dp,
    contentDescription: String? = null
) {
    Box(
        modifier = Modifier.size(size).background(color = color, shape = CircleShape)
            .semantics { if (contentDescription != null) this.contentDescription = contentDescription }
    )
}

@Composable
fun LegendRingOutside(
    ringColor: Color,
    itemDiameter: Dp = 14.dp,
    ringStroke: Dp = 2.dp
) {
    // El tamaño total debe incluir el aro para que quede completamente fuera del item
    val totalSize = itemDiameter + ringStroke * 2

    Canvas(modifier = Modifier.size(totalSize)) {
        val strokePx = ringStroke.toPx()
        // radio del stroke (centrado en su propio grosor) para que quede EXTERIOR al item
        val radius = (size.minDimension - strokePx) / 2f
        drawCircle(
            color = ringColor,
            radius = radius,
            center = center,
            style = Stroke(width = strokePx, cap = StrokeCap.Round)
        )
    }
}

