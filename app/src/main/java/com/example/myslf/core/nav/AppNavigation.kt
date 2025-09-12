package com.example.myslf.core.nav

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myslf.core.nav.screens.Screen
import com.example.myslf.presentation.addScreens.addNutrition.AddNutritionUI
import com.example.myslf.presentation.addScreens.addRecovery.AddRecoveryUI
import com.example.myslf.presentation.addScreens.addWater.AddWaterScreen
import com.example.myslf.presentation.addScreens.addWeight.AddWeightUI
import com.example.myslf.presentation.categories.StepsCategoryUI
import com.example.myslf.presentation.home.ui.HomeScreenUI
import com.example.myslf.presentation.onBoarding.StartOnBoardingUI
import com.example.myslf.presentation.signUpGoogle.WelcomeScreen
import com.google.firebase.auth.FirebaseAuth


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation(paddingValues: PaddingValues) {
    val navController: NavHostController = rememberNavController()
    val user= FirebaseAuth.getInstance().currentUser
    var startDestination = Screen.Welcome.route
    if (user!=null){
        startDestination= Screen.Home.route
    }else{
        startDestination= Screen.Welcome.route
    }
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(paddingValues, goToStartOnBoardingUI = {
                navController.navigate(Screen.StartOnBoarding.route)
            })
        }
        composable(Screen.StartOnBoarding.route) {
            StartOnBoardingUI()
        }
        composable(Screen.Home.route) {
            HomeScreenUI(
                openAddWaterUI ={
                    navController.navigate(Screen.AddWater.route)
                },
                openAddWeightUI ={
                    navController.navigate(Screen.AddWeight.route)
                },
                openAddRecovery = {
                    navController.navigate(Screen.AddRecovery.route)
                },
                openAddNutrition = {
                    navController.navigate(Screen.AddNutrition.route)
                },
                openStepsCategory = {
                    navController.navigate(Screen.StepsCategory.route)
                }
            )
        }
        composable(Screen.AddWater.route) {
            AddWaterScreen(
                goBack = {navController.navigate(Screen.Home.route)},
                goToDayScreenUI = {navController.navigate(Screen.Home.route)}
            )
        }
        composable(Screen.AddWeight.route) {
            AddWeightUI(
                onCancel = {
                    navController.navigate(Screen.Home.route){popUpTo(Screen.Home.route){inclusive=true} }
                },
                goToDayContentUI = {
                    navController.navigate(Screen.Home.route){popUpTo(Screen.Home.route){inclusive=true} }
                }

            )
        }
        composable(Screen.AddRecovery.route) {
            AddRecoveryUI(
                onBackClick ={},
                onAddActivityClick = {},
                onAddToDiaryClick ={}
            ) { }
        }
        composable(Screen.AddNutrition.route) {
            AddNutritionUI(
                onAddToDiaryClick = {},
                onBackClick = {}
            ) { }
        }
        composable(Screen.StepsCategory.route) {
            StepsCategoryUI()
        }
    }
}
