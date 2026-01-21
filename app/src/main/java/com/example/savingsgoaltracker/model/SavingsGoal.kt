package com.example.savingsgoaltracker.model

import kotlinx.serialization.Serializable

@Serializable
data class SavingsGoal(
    val name: String,
    val targetAmount: Double,
    val targetDate: String,
    val contributions: List<Contribution> = emptyList()

)
