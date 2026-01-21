package com.example.savingsgoaltracker.sharedPref

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.savingsgoaltracker.model.SavingsGoal
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.encodeToString

import kotlinx.serialization.json.Json

class PrefsManager(private val context: Context) {

    private val prefs = context.getSharedPreferences("goals_pref", Context.MODE_PRIVATE)

    fun getAllGoals(): List<SavingsGoal> {
        val json = prefs.getString("goals_list", "[]") ?: "[]"
        return try {
            Json.decodeFromString(json)
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveAllGoals(goals: List<SavingsGoal>) {
        val json = Json.encodeToString(goals)
        prefs.edit().putString("goals_list", json).apply()
    }

    fun saveGoal(goal: SavingsGoal) {
        val currentGoals = getAllGoals().toMutableList() // read existing
        currentGoals.add(goal)                           // append new
        saveAllGoals(currentGoals)                       // save full list
    }
}
