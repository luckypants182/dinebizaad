package com.luckypantsstudios.dinebizaad.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.ui.components.alphabet.AlphabetsView
import com.luckypantsstudios.dinebizaad.ui.components.MainView

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = MainView
    ) {
        composable<MainView> {
            MainView(navController = navController)
        }
        composable<AlphabetsView> {
            AlphabetsView(navController = navController)
        }
    }
}
