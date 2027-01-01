package com.example.memo.feature.welcome.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.memo.core.datastore.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WelcomeViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    fun onGetStartedClicked(onNavigateToHome: () -> Unit) {
        viewModelScope.launch {
            userPreferencesRepository.setWelcomePagePassed(true)
            onNavigateToHome()
        }
    }
}
