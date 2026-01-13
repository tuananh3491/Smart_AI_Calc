package com.example.smart_ui_calc.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smart_ui_calc.ui.features.Home.HomeScreen
import com.example.smart_ui_calc.ui.features.basic_caculator.BasicCalculatorScreen
import com.example.smart_ui_calc.ui.features.language.LanguageScreen
import com.example.smart_ui_calc.ui.features.splash.SplashScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onNavigateToMain = {
                navController.navigate(Screen.Language.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Language.route) {
            LanguageScreen(onContinue = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Language.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Home.route) {
            HomeScreen(onMenuClick = { route ->
                navController.navigate(route)
            })
        }
        composable(Screen.BasicCalculator.route) {
            BasicCalculatorScreen(onBack = {navController.popBackStack()
            })
        }
    }
}