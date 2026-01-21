package com.example.savingsgoaltracker.viewmodel

import androidx.lifecycle.ViewModel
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
        prefsManager.saveGoal(goal)               // save in prefs
        _goals.value = prefsManager.getAllGoals() // refresh list from prefs
    }

    fun refreshGoals() {
        _goals.value = prefsManager.getAllGoals()
    }
}

