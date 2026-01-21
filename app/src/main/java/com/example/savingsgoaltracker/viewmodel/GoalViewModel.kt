package com.example.savingsgoaltracker.viewmodel

import androidx.lifecycle.ViewModel
import com.example.savingsgoaltracker.model.Contribution
import com.example.savingsgoaltracker.model.SavingsGoal
import com.example.savingsgoaltracker.sharedPref.PrefsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class GoalViewModel @Inject constructor(
    private val prefsManager: PrefsManager
) : ViewModel() {

    private val _goals = MutableStateFlow<List<SavingsGoal>>(prefsManager.getAllGoals())
    val goals: StateFlow<List<SavingsGoal>> = _goals

    fun saveGoal(goal: SavingsGoal) {
        prefsManager.saveGoal(goal)
        _goals.value = prefsManager.getAllGoals()
    }

    fun refreshGoals() {
        _goals.value = prefsManager.getAllGoals()
    }

    fun addContribution(goalName: String, contribution: Contribution) {
        val allGoals = prefsManager.getAllGoals().toMutableList()
        val index = allGoals.indexOfFirst { it.name == goalName }
        if (index != -1) {
            val goal = allGoals[index]
            val updatedGoal = goal.copy(contributions = goal.contributions + contribution)
            allGoals[index] = updatedGoal
            prefsManager.saveAllGoals(allGoals)
            _goals.value = allGoals
        }
    }

}

