package com.example.campus360.uip.types

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.campus360.data.LocationsData
import com.example.campus360.model.Location
import com.example.campus360.uip.components.FromSelectionDialog

@Composable
fun TypesScreen(
    navController: NavController,
    onBack: () -> Unit
) {
    var selectedBlock by remember { mutableStateOf<String?>(null) }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var selectedLocation by remember { mutableStateOf<Location?>(null) }
    var showFromDialog by remember { mutableStateOf(false) }

    val blocks = listOf("Block J")
    val categories = listOf("Class", "Lab", "Others")

    val filteredLocations = remember(selectedBlock, selectedCategory) {
        LocationsData.locations.filter { loc ->
            val inBlockJ = loc.block.equals("J", true)
            val matchesType = when (selectedCategory) {
                "Class" -> loc.type.equals("class", true)
                "Lab" -> loc.type.equals("lab", true)
                "Others" ->
                    !loc.type.equals("class", true) &&
                            !loc.type.equals("lab", true)
                else -> false
            }
            inBlockJ && matchesType
        }
    }

    Scaffold(
        bottomBar = {
            Button(
                onClick = {
                    when {
                        selectedLocation != null -> selectedLocation = null
                        selectedCategory != null -> selectedCategory = null
                        selectedBlock != null -> selectedBlock = null
                        else -> onBack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Back", color = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            when {

                // 🟦 STEP 1: BLOCK
                selectedBlock == null -> {
                    Text("Select Block", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(12.dp))

                    LazyColumn {
                        items(blocks) { block ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clickable { selectedBlock = block },
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Box(Modifier.padding(16.dp)) {
                                    Text(block)
                                }
                            }
                        }
                    }
                }

                // 🟨 STEP 2: CATEGORY
                selectedCategory == null -> {
                    Text(selectedBlock!!, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(12.dp))

                    LazyColumn {
                        items(categories) { cat ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clickable { selectedCategory = cat },
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Box(Modifier.padding(16.dp)) {
                                    Text(cat)
                                }
                            }
                        }
                    }
                }

                // 🟩 STEP 3: LOCATIONS
                else -> {
                    Text(
                        "$selectedCategory in $selectedBlock",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(12.dp))

                    LazyColumn {
                        items(filteredLocations) { loc ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(Modifier.weight(1f)) {
                                        Text(loc.displayName)
                                        Text(
                                            "Floor ${loc.floor}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }

                                    Button(
                                        onClick = {
                                            selectedLocation = loc
                                            showFromDialog = true
                                        },
                                    ) {
                                        Text("Navigate")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // 🔽 FROM SELECTION DIALOG
    if (showFromDialog && selectedLocation != null) {
        FromSelectionDialog(
            locations = LocationsData.locations,
            onDismiss = {
                showFromDialog = false
                selectedLocation = null
            },
            onSelect = { fromLoc ->
                navController.navigate(
                    "map/${fromLoc.id}/${selectedLocation!!.id}/${selectedLocation!!.floor}"
                )
                showFromDialog = false
                selectedLocation = null
            }
        )
    }
}
