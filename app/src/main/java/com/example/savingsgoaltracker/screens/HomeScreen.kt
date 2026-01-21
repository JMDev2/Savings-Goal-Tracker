package com.example.savingsgoaltracker.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.savingsgoaltracker.viewmodel.GoalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: GoalViewModel = hiltViewModel()
) {
    val goals by viewModel.goals.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text("Savings Goals") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,
                titleContentColor = MaterialTheme.colorScheme.onPrimary
            )) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if (goals.isEmpty()) {
                Text(
                    "You do not have any goals yet.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    items(goals) { goal ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable {
                                    // Navigate to details screen, passing the goal name
                                    navController.navigate("goal_details_screen/${goal.name}")
                                }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Goal: ${goal.name}", style = MaterialTheme.typography.bodyLarge)
                                Text("Target Amount: ${goal.targetAmount}", style = MaterialTheme.typography.bodyLarge)
                                Text("Target Date: ${goal.targetDate}", style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Refresh button to reload goals immediately
            Button(
                onClick = { viewModel.refreshGoals() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Refresh to view the latest goals")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Navigate to Add Goal screen
            Button(
                onClick = { navController.navigate("add_goal_screen") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Goal")
            }
        }
    }
}

