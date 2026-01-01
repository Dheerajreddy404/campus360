package com.example.campus360.uip.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campus360.data.*
import com.example.campus360.model.Route
import com.example.campus360.uip.components.ZoomableGrid
import kotlin.math.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreenWrapperWithFloor(
    fromId: String,
    toId: String,
    defaultFloor: Int,
    onBack: () -> Unit
) {
    val locationRepo = remember { LocationRepository() }
    val gridRepo = remember { GridRepository() }
    val routeCalc = remember { RouteCalculator() }

    var currentFloor by remember { mutableStateOf(defaultFloor) }

    val fromLoc = locationRepo.getLocationById(fromId)
    val toLoc = locationRepo.getLocationById(toId)

    val grid = remember(currentFloor) {
        gridRepo.getGrid(currentFloor)
    }

    // start & end only if they belong to this floor
    val start = fromLoc?.takeIf { it.floor == currentFloor }?.let { it.x to it.y }
    val end = toLoc?.takeIf { it.floor == currentFloor }?.let { it.x to it.y }

    // 🚫 block ONLY class & lab
    val blockedCells = remember(currentFloor) {
        LocationsData.locationsForFloor(currentFloor)
            .filter { it.type.equals("class", true) || it.type.equals("lab", true) }
            .map { it.x to it.y }
            .toSet()
    }

    val allowedCells = setOfNotNull(start, end)

    // 🔑 stair pair (already working in your project)
    val stairPair = remember(fromLoc, toLoc) {
        if (fromLoc != null && toLoc != null && fromLoc.floor != toLoc.floor) {
            StairHelper.findStairPair(
                LocationsData.locations,
                fromLoc.floor,
                toLoc.floor
            )
        } else null
    }

    // 🧠 ROUTE PER FLOOR (THIS FIXES J101 → J001)
    val route = remember(currentFloor, grid, stairPair) {
        when {
            fromLoc == null || toLoc == null -> Route(emptyList())

            // same floor → direct route
            fromLoc.floor == toLoc.floor && start != null && end != null -> {
                routeCalc.findRoute(
                    grid,
                    start,
                    end,
                    blockedCells - allowedCells
                )
            }

            // multi-floor routing
            stairPair != null -> {
                when (currentFloor) {

                    // source floor: start → stair.from
                    fromLoc.floor -> {
                        val stairStart = stairPair.from.x to stairPair.from.y
                        if (start == null) Route(emptyList())
                        else routeCalc.findRoute(
                            grid,
                            start,
                            stairStart,
                            blockedCells - allowedCells
                        )
                    }

                    // destination floor: stair.to → end
                    toLoc.floor -> {
                        val stairEnd = stairPair.to.x to stairPair.to.y
                        if (end == null) Route(emptyList())
                        else routeCalc.findRoute(
                            grid,
                            stairEnd,
                            end,
                            blockedCells - allowedCells
                        )
                    }

                    else -> Route(emptyList())
                }
            }

            else -> Route(emptyList())
        }
    }

    val labelsMap = remember(currentFloor) {
        LocationsData.locationsForFloor(currentFloor)
            .associate { (it.x to it.y) to it.displayName }
    }

    val instructions = remember(fromLoc, toLoc) {
        InstructionTextHelper.buildInstructions(fromLoc, toLoc)
    }

    val rows = max(1, grid.size)
    val cols = max(1, grid[0].size)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("$fromId → $toId (Floor $currentFloor)") }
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

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(12.dp)
                .fillMaxSize()
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                CampusMapData.availableFloors().forEach { floor ->
                    Button(
                        onClick = { currentFloor = floor },
                        modifier = Modifier.padding(4.dp)
                    ) {
                        Text("Floor $floor")
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(cols.toFloat() / rows.toFloat())
            ) {
                ZoomableGrid(
                    grid = grid,
                    path = route.path,   // 🔵 BLUE PATH NOW WORKS
                    start = start,
                    end = end,
                    labels = labelsMap,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(12.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = "Navigation Instructions",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    instructions.forEach {
                        Text("• $it")
                    }
                }
            }
        }
    }
}
