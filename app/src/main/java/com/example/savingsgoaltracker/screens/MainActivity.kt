package com.example.savingsgoaltracker.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = "home_screen"
            ) {
                composable("home_screen") {
                    HomeScreen(navController)
                }
                composable("add_goal_screen") {
                    AddGoalScreen(navController)
                }
                composable(
                    route = "goal_details_screen/{goalName}",
                    arguments = listOf(navArgument("goalName") { type = NavType.StringType })
                ) { backStackEntry ->
                    val goalName = backStackEntry.arguments?.getString("goalName") ?: ""
                    GoalDetailsScreen(navController, goalName)
                }
            }
        }

    }
}
