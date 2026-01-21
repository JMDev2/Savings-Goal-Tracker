package com.example.savingsgoaltracker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savingsgoaltracker.repository.SavingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SavingsViewModel @Inject constructor(
    private val repository: SavingsRepository
) : ViewModel() {

}
