package com.arogyasnidhi.app.data.repository

import com.arogyasnidhi.app.data.preferences.UserPreferences
import com.arogyasnidhi.app.data.remote.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService,
    private val userPreferences: UserPreferences
) {
    suspend fun login(email: String, password: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            // In production: val response = apiService.login(email, password)
            // Simulate for now
            kotlinx.coroutines.delay(1200)
            if (email.contains("@") && password.length >= 6) {
                userPreferences.saveLoginState(true, email.substringBefore("@").replaceFirstChar { it.uppercase() })
            } else {
                throw Exception("Invalid email or password")
            }
        }
    }

    suspend fun signup(username: String, email: String, password: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            kotlinx.coroutines.delay(1500)
            userPreferences.saveLoginState(true, username)
        }
    }

    suspend fun logout() {
        userPreferences.clearSession()
    }
}