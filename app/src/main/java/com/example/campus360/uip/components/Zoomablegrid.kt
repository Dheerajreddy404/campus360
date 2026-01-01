package com.example.campus360.uip.components

import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp

@Composable
fun ZoomableGrid(
    grid: Array<IntArray>,
    path: List<Pair<Int, Int>>,
    start: Pair<Int, Int>?,
    end: Pair<Int, Int>?,
    labels: Map<Pair<Int, Int>, String>,
    modifier: Modifier = Modifier,
    minScale: Float = 0.6f,
    maxScale: Float = 3f,
    initialScale: Float = 1f
) {
    var scale by remember { mutableStateOf(initialScale) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    var containerSize by remember { mutableStateOf(IntSize.Zero) }

    Box(
        modifier = modifier
            .onSizeChanged { containerSize = it }
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    scale = (scale * zoom).coerceIn(minScale, maxScale)
                    offsetX += pan.x
                    offsetY += pan.y
                }
            }
    ) {
        Box(
            modifier = Modifier
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offsetX
                    translationY = offsetY
                }
                .align(Alignment.Center)
        ) {
            // 🔑 THIS IS THE IMPORTANT PART
            GridView(
                grid = grid,
                path = path,       // ✅ PATH PASSED CORRECTLY
                start = start,
                end = end,
                labels = labels
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FloatingActionButton(onClick = {
                scale = (scale * 1.25f).coerceAtMost(maxScale)
            }) { Text("+") }

            FloatingActionButton(onClick = {
                scale = (scale / 1.25f).coerceAtLeast(minScale)
            }) { Text("−") }

            FloatingActionButton(onClick = {
                scale = initialScale
                offsetX = 0f
                offsetY = 0f
            }, containerColor = Color.DarkGray) {
                Text("⟳")
            }
        }
    }
}
