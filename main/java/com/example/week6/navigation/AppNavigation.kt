package com.example.week6.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.week6.ui.screens.FoodDeliveryScreen
import com.example.week6.ui.screens.MainScreen
import com.example.week6.ui.screens.PandamartScreen

enum class AppScreen {
    Main,
    FoodDelivery,
    Pandamart
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreen.Main.name
    ) {
        composable(route = AppScreen.Main.name) {
            MainScreen(navController = navController)
        }
        composable(route = AppScreen.FoodDelivery.name) {
            FoodDeliveryScreen(navController = navController)
        }
        composable(route = AppScreen.Pandamart.name) {
            PandamartScreen(navController = navController)
        }
    }
}