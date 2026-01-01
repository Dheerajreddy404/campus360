package com.example.campus360.uip.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.model.Location

private enum class FromStep {
    ROOT,       // Block / POI
    BLOCK,      // Locations in block
    POI         // POI locations
}

@Composable
fun FromSelectionDialog(
    locations: List<Location>,
    onDismiss: () -> Unit,
    onSelect: (Location) -> Unit
) {
    var step by remember { mutableStateOf(FromStep.ROOT) }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = {
                    if (step == FromStep.ROOT) onDismiss()
                    else step = FromStep.ROOT
                }
            ) {
                Text(if (step == FromStep.ROOT) "Close" else "Back")
            }
        },
        text = {
            Column {

                Text(
                    text = when (step) {
                        FromStep.ROOT -> "Choose starting point"
                        FromStep.BLOCK -> "Select location in Block J"
                        FromStep.POI -> "Select Point of Interest"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                LazyColumn(
                    modifier = Modifier.heightIn(max = 360.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    // 🟦 ROOT
                    if (step == FromStep.ROOT) {
                        item {
                            SelectionCard("Block J") {
                                step = FromStep.BLOCK
                            }
                        }
                        item {
                            SelectionCard("Points of Interest") {
                                step = FromStep.POI
                            }
                        }
                    }

                    // 🟩 BLOCK LOCATIONS (DEDUPED)
                    if (step == FromStep.BLOCK) {
                        items(
                            locations
                                .filter { it.block == "J" }
                                .distinctBy { it.displayName to it.floor }
                        ) { loc ->
                            LocationCard(loc) {
                                onSelect(loc)
                            }
                        }
                    }

                    // 🟪 POI LOCATIONS (DEDUPED)
                    if (step == FromStep.POI) {
                        items(
                            locations
                                .filter { it.type.equals("poi", true) }
                                .distinctBy { it.displayName to it.floor }
                        ) { loc ->
                            LocationCard(loc) {
                                onSelect(loc)
                            }
                        }
                    }
                }
            }
        }
    )
}

/* ---------- UI Components ---------- */

@Composable
private fun SelectionCard(
    text: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            Text(text)
        }
    }
}

@Composable
private fun LocationCard(
    loc: Location,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(loc.displayName)
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Block ${loc.block} • Floor ${loc.floor}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
