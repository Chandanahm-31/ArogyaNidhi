package com.arogyasnidhi.app.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import com.arogyasnidhi.app.data.preferences.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val userPreferences: UserPreferences
) : ViewModel() {
    val userName = userPreferences.userName
}