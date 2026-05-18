package com.arogyasnidhi.app.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arogyasnidhi.app.data.preferences.UserPreferences
import com.arogyasnidhi.app.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userPreferences: UserPreferences,
    private val authRepository: AuthRepository
) : ViewModel() {

    val isDarkTheme = userPreferences.isDarkTheme

    fun toggleDarkTheme(isDark: Boolean) {
        viewModelScope.launch { userPreferences.setDarkTheme(isDark) }
    }

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }
}