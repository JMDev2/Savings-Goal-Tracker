package com.example.savingsgoaltracker.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.savingsgoaltracker.model.Contribution
import com.example.savingsgoaltracker.viewmodel.GoalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoalDetailsScreen(
    navController: NavHostController,
    goalName: String,
    viewModel: GoalViewModel = hiltViewModel()
) {
    val goals by viewModel.goals.collectAsState()
    val goal = goals.find { it.name == goalName }

    var contributionAmount by remember { mutableStateOf("") }
    var contributionDate by remember { mutableStateOf("") } // optional

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(goal?.name ?: "Goal Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )

        }
    ) { paddingValues ->
        if (goal == null) {
            Text("Goal not found", modifier = Modifier.padding(16.dp))
            return@Scaffold
        }

        val totalSaved = goal.contributions.sumOf { it.amount }
        val remaining = goal.targetAmount - totalSaved



        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text("Target Amount: ${goal.targetAmount}", style = MaterialTheme.typography.bodyLarge)
            Text("Total Saved: $totalSaved", style = MaterialTheme.typography.bodyLarge)
            Text("Remaining: $remaining", style = MaterialTheme.typography.bodyLarge)


            val totalSaved = goal.contributions.sumOf { it.amount }
            val progressPercent = if (goal.targetAmount > 0)
                ((totalSaved / goal.targetAmount) * 100).coerceAtMost(100.0)
            else 0.0

            Text(
                "Progress: ${"%.1f".format(progressPercent)}%",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = (progressPercent / 100).toFloat(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            if (progressPercent >= 100) {
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "🎉 Congratulations! You have achieved your savings goal.",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32), // Green success color
                    modifier = Modifier.fillMaxWidth()
                )
            }


            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = contributionAmount,
                onValueChange = { contributionAmount = it },
                label = { Text("Contribution Amount") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = contributionDate,
                onValueChange = { contributionDate = it },
                label = { Text("Contribution Date (optional)") },
                placeholder = { Text("YYYY-MM-DD") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    val amount = contributionAmount.toDoubleOrNull() ?: 0.0
                    if (amount > 0) {
                        val contribution = Contribution(amount, contributionDate)
                        viewModel.addContribution(goal.name, contribution)
                        contributionAmount = ""
                        contributionDate = ""
                        Toast.makeText(navController.context, "Contribution added!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Contribution")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Contributions:", style = MaterialTheme.typography.titleMedium)
            LazyColumn {
                items(goal.contributions) { contrib ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {

                        val totalSaved = goal.contributions.sumOf { it.amount }
                        val progressPercent = if (goal.targetAmount > 0)
                            ((totalSaved / goal.targetAmount) * 100).coerceAtMost(100.0)
                        else 0.0

                        Column(modifier = Modifier.padding(8.dp)) {
                            Text("Total Contribution: ${contrib.amount}", style = MaterialTheme.typography.bodyMedium)
                            Text("Date: ${if (contrib.date.isEmpty()) "No date" else contrib.date}", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                text = "Progress: ${"%.1f".format(progressPercent)}%",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                        }
                    }
                }
            }
        }
    }
}



