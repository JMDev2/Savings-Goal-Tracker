package com.example.savingsgoaltracker.sharedPref

import android.content.Context
import com.example.savingsgoaltracker.model.SavingsGoal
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
        val currentGoals = getAllGoals().toMutableList()
        currentGoals.add(goal)
        saveAllGoals(currentGoals)
    }
}
