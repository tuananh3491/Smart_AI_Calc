package com.example.smart_ui_calc.navigation

sealed class Screen(val route: String) {
    object Home: Screen("home")
    object Splash: Screen("splash")
    object Language: Screen("language")
    object BasicCalculator: Screen("basic calculator")
    object History: Screen("history")
}