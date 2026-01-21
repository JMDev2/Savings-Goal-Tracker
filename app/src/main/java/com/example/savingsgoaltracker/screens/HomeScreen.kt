package com.example.savingsgoaltracker.screens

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
        topBar = { TopAppBar(title = { Text("Savings Goals") }) }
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
                LazyColumn {
                    items(goals) { goal ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Goal: ${goal.name}", style = MaterialTheme.typography.bodyMedium)
                                Text("Target Amount: ${goal.targetAmount}", style = MaterialTheme.typography.bodyMedium)
                                Text("Target Date: ${goal.targetDate}", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.refreshGoals() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Refresh to view the latest goals")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { navController.navigate("add_goal_screen") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Goal")
            }
        }
    }
}


