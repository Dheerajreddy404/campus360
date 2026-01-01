package com.example.campus360.uip.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun MenuScreen(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFFF1F6),
                        Color(0xFFFFE4EC)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Choose an option",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF555555)
            )

            Spacer(modifier = Modifier.height(36.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp), // ✅ KEY FIX
                modifier = Modifier.fillMaxWidth()
            ) {

                GradientButton(
                    text = "Room Types",
                    icon = Icons.Default.Menu,
                    gradient = Brush.horizontalGradient(
                        listOf(
                            Color(0xFFFF8A65),
                            Color(0xFFFF4081)
                        )
                    ),
                    onClick = { navController.navigate("types") }
                )

                GradientButton(
                    text = "Map: From → To",
                    icon = Icons.Default.Search,
                    gradient = Brush.horizontalGradient(
                        listOf(
                            Color(0xFF5C6BC0),
                            Color(0xFF8E24AA)
                        )
                    ),
                    onClick = { navController.navigate("search") }
                )

                GradientButton(
                    text = "Points of Interest",
                    icon = Icons.Default.LocationOn,
                    gradient = Brush.horizontalGradient(
                        listOf(
                            Color(0xFF43CEA2),
                            Color(0xFF185A9D)
                        )
                    ),
                    onClick = { navController.navigate("poi") }
                )
            }
        }
    }
}


@Composable
private fun GradientButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    gradient: Brush,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 8.dp,
            pressedElevation = 2.dp
        ),
        contentPadding = PaddingValues()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient, RoundedCornerShape(50)),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = text,
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = text,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                )
            }
        }
    }
}


