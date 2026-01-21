package com.example.savingsgoaltracker.model

@kotlinx.serialization.Serializable
data class Contribution(
    val amount: Double,
    val date: String
)
