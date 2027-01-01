package com.example.memo.core.common.screen

import androidx.lifecycle.ViewModel
import com.example.memo.core.datastore.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    suspend fun isWelcomePagePassed(): Boolean {
        return userPreferencesRepository.isWelcomePagePassed.first()
    }
}
