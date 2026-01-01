package com.example.campus360.uip.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.campus360.uip.home.SplashScreen
import com.example.campus360.uip.home.MenuScreen
import com.example.campus360.uip.search.SearchScreen
import com.example.campus360.uip.types.TypesScreen
import com.example.campus360.uip.pois.POIScreen   // ✅ IMPORTANT
import com.example.campus360.uip.navigation.MapScreenWrapperWithFloor

@Composable
fun NavigationScreen() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // 1️⃣ Splash
        composable("splash") {
            SplashScreen(navController = navController)
        }

        // 2️⃣ Menu
        composable("menu") {
            MenuScreen(navController = navController)
        }

        // 3️⃣ Search (From → To)
        composable("search") {
            SearchScreen(
                onShowMap = { fromId, toId ->
                    navController.navigate("map/$fromId/$toId/0")
                },
                onBack = { navController.popBackStack() }
            )
        }

        // 4️⃣ Room Types
        composable("types") {
            TypesScreen(
                navController = navController,
                onBack = { navController.popBackStack() }
            )
        }

        // 5️⃣ POI Screen ✅
        composable("poi") {
            POIScreen(
                navController = navController,
                onBack = { navController.popBackStack() }
            )
        }

        // 6️⃣ Map Screen
        composable(
            route = "map/{from}/{to}/{floor}",
            arguments = listOf(
                navArgument("from") { type = NavType.StringType },
                navArgument("to") { type = NavType.StringType },
                navArgument("floor") { type = NavType.IntType }
            )
        ) { entry ->

            val from = entry.arguments?.getString("from") ?: ""
            val to = entry.arguments?.getString("to") ?: ""
            val floor = entry.arguments?.getInt("floor") ?: 0

            MapScreenWrapperWithFloor(
                fromId = from,
                toId = to,
                defaultFloor = floor,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
