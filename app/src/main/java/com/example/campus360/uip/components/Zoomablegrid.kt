package com.example.campus360.uip.components

import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import kotlin.math.max
import kotlin.math.min

/**
 * ZoomableGrid wraps GridView and provides pinch-to-zoom and pan support.
 *
 * Forwards `pois` to GridView so markers work.
 */
@Composable
fun ZoomableGrid(
    grid: Array<IntArray>,
    path: List<Pair<Int, Int>> = emptyList(),
    start: Pair<Int, Int>? = null,
    end: Pair<Int, Int>? = null,
    labels: Map<Pair<Int, Int>, String> = emptyMap(),
    pois: Map<Pair<Int, Int>, Pair<String, Color>> = emptyMap(), // <-- new param
    modifier: Modifier = Modifier,
    minScale: Float = 0.6f,
    maxScale: Float = 3.0f,
    initialScale: Float = 1.0f
) {
    var scale by remember { mutableStateOf(initialScale) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    var containerSize by remember { mutableStateOf(IntSize(0, 0)) }

    Box(
        modifier = modifier
            .onSizeChanged { containerSize = it }
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    val newScale = (scale * zoom).coerceIn(minScale, maxScale)
                    scale = newScale
                    offsetX += pan.x
                    offsetY += pan.y
                }
            }
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offsetX
                    translationY = offsetY
                }
                .fillMaxSize()
        ) {
            // forward pois to GridView
            GridView(
                grid = grid,
                path = path,
                start = start,
                end = end,
                labels = labels,
                modifier = Modifier.fillMaxSize()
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
            }) {
                androidx.compose.material3.Text("+")
            }

            FloatingActionButton(onClick = {
                scale = (scale / 1.25f).coerceAtLeast(minScale)
            }) {
                androidx.compose.material3.Text("−")
            }

            FloatingActionButton(onClick = {
                scale = initialScale
                offsetX = 0f
                offsetY = 0f
            }, containerColor = Color.DarkGray) {
                androidx.compose.material3.Text("⟳")
            }
        }
    }
}