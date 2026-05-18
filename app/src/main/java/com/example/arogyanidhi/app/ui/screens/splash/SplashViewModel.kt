package com.arogyasnidhi.app.ui.screens.splash

import androidx.lifecycle.ViewModel
import com.arogyasnidhi.app.data.preferences.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val userPreferences: UserPreferences
) : ViewModel() {
    val isLoggedIn = userPreferences.isLoggedIn
    val hasSeenOnboarding = userPreferences.hasSeenOnboarding
}