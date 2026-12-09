package com.example.memo.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.memo.core.datastore.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    val isWelcomePagePassed: StateFlow<Boolean> = userPreferencesRepository.isWelcomePagePassed
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    fun setWelcomePagePassed(passed: Boolean) {
        viewModelScope.launch {
            userPreferencesRepository.setWelcomePagePassed(passed)
        }
    }

    fun resetWelcomePagePassed() {
        viewModelScope.launch {
            userPreferencesRepository.setWelcomePagePassed(false)
        }
    }
}
