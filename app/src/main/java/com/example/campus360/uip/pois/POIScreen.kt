package com.example.campus360.uip.pois

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.campus360.data.LocationRepository
import com.example.campus360.model.Location
import com.example.campus360.uip.components.FromSelectionDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun POIScreen(
    navController: NavController,
    onBack: () -> Unit
) {
    val repo = remember { LocationRepository() }

    // ✅ POIs only, remove duplicates by displayName
    val poiLocations = remember {
        repo.getAllLocations()
            .filter { it.type.equals("poi", true) }
            .distinctBy { it.displayName }
    }

    var showFromDialog by remember { mutableStateOf(false) }
    var selectedPOI by remember { mutableStateOf<Location?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Points of Interest") }
            )
        },
        bottomBar = {
            Button(
                onClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text("Back")
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(poiLocations) { poi ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = poi.displayName,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Block ${poi.block} • Floor ${poi.floor}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        Button(
                            onClick = {
                                selectedPOI = poi
                                showFromDialog = true
                            }
                        ) {
                            Text("Navigate")
                        }
                    }
                }
            }
        }
    }

    // 🔽 FROM selection dialog
    if (showFromDialog && selectedPOI != null) {
        FromSelectionDialog(
            locations = repo.getAllLocations(),
            onDismiss = {
                showFromDialog = false
                selectedPOI = null
            },
            onSelect = { fromLoc ->

                val toLoc = selectedPOI!!

                // ✅ IMPORTANT FIX IS HERE
                navController.navigate(
                    "map/${fromLoc.id}/${toLoc.id}/${fromLoc.floor}"
                )

                showFromDialog = false
                selectedPOI = null
            }
        )
    }
}
