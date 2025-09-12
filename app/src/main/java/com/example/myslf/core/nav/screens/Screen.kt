package com.example.myslf.core.nav.screens

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object StartOnBoarding: Screen("onboarding")
    object Home: Screen("home")
    object AddWater: Screen("add_water")
    object AddWeight: Screen("add_weight")
    object AddRecovery: Screen("add_recovery")
    object AddNutrition: Screen("add_nutrition")
    object StepsCategory: Screen("steps_category")
}
