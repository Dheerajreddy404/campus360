package com.example.campus360.uip.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GridView(
    grid: Array<IntArray>,
    path: List<Pair<Int, Int>>,
    start: Pair<Int, Int>?,
    end: Pair<Int, Int>?,
    labels: Map<Pair<Int, Int>, String> = emptyMap(),
    modifier: Modifier = Modifier
) {
    val rows = grid.size
    val cols = grid[0].size

    Column(modifier = modifier) {
        for (y in 0 until rows) {
            Row {
                for (x in 0 until cols) {

                    val cellColor = when {
                        start == Pair(x, y) -> Color(0xFF4CAF50) // green
                        end == Pair(x, y) -> Color(0xFFD32F2F)   // red
                        path.contains(Pair(x, y)) -> Color(0xFF90CAF9)
                        grid[y][x] == 1 -> Color.LightGray       // wall
                        else -> Color.White
                    }

                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .border(0.5.dp, Color.Gray)
                            .background(cellColor),
                        contentAlignment = Alignment.Center
                    ) {
                        labels[Pair(x, y)]?.let { label ->
                            Text(
                                text = label,
                                fontSize = 9.sp,
                                maxLines = 1,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}
