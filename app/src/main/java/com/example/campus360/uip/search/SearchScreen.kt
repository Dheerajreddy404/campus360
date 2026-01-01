package com.example.campus360.uip.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.campus360.data.LocationsData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onShowMap: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val allLocations = remember {
        LocationsData.locations.map { it.displayName }.sorted()
    }

    var fromText by remember { mutableStateOf(TextFieldValue("")) }
    var toText by remember { mutableStateOf(TextFieldValue("")) }

    var showFromSuggestions by remember { mutableStateOf(false) }
    var showToSuggestions by remember { mutableStateOf(false) }

    val fromSuggestions = remember(fromText.text) {
        allLocations.filter {
            it.contains(fromText.text, ignoreCase = true)
        }
    }

    val toSuggestions = remember(toText.text) {
        allLocations.filter {
            it.contains(toText.text, ignoreCase = true)
        }
    }

    val fromValid = allLocations.contains(fromText.text)
    val toValid = allLocations.contains(toText.text)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Choose Locations") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize()
        ) {

            // FROM
            Text("From", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = fromText,
                onValueChange = {
                    fromText = it
                    showFromSuggestions = true
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Type room name (e.g. J101)") },
                isError = fromText.text.isNotEmpty() && !fromValid
            )

            if (showFromSuggestions && fromSuggestions.isNotEmpty()) {
                SuggestionList(
                    suggestions = fromSuggestions,
                    onSelect = {
                        fromText = TextFieldValue(it)
                        showFromSuggestions = false
                    }
                )
            }

            if (fromText.text.isNotEmpty() && !fromValid) {
                Text(
                    text = "Invalid room",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(16.dp))

            // TO
            Text("To", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = toText,
                onValueChange = {
                    toText = it
                    showToSuggestions = true
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Type destination") },
                isError = toText.text.isNotEmpty() && !toValid
            )

            if (showToSuggestions && toSuggestions.isNotEmpty()) {
                SuggestionList(
                    suggestions = toSuggestions,
                    onSelect = {
                        toText = TextFieldValue(it)
                        showToSuggestions = false
                    }
                )
            }

            if (toText.text.isNotEmpty() && !toValid) {
                Text(
                    text = "Invalid room",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(32.dp))

            // BUTTONS
            Button(
                onClick = {
                    onShowMap(fromText.text, toText.text)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = fromValid && toValid
            ) {
                Text("Show Route")
            }

            Spacer(Modifier.height(12.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        }
    }
}

@Composable
private fun SuggestionList(
    suggestions: List<String>,
    onSelect: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        LazyColumn(
            modifier = Modifier.heightIn(max = 200.dp)
        ) {
            items(suggestions) { item ->
                Text(
                    text = item,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelect(item) }
                        .padding(12.dp)
                )
            }
        }
    }
}
