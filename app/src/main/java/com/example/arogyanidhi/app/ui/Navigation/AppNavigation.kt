package com.arogyasnidhi.app.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.arogyasnidhi.app.ui.screens.assistant.AIAssistantScreen
import com.arogyasnidhi.app.ui.screens.auth.ForgotPasswordScreen
import com.arogyasnidhi.app.ui.screens.auth.LoginScreen
import com.arogyasnidhi.app.ui.screens.auth.SignupScreen
import com.arogyasnidhi.app.ui.screens.dashboard.DashboardScreen
import com.arogyasnidhi.app.ui.screens.documents.DocumentTrackerScreen
import com.arogyasnidhi.app.ui.screens.eligibility.EligibilityQuizScreen
import com.arogyasnidhi.app.ui.screens.eligibility.EligibilityResultScreen
import com.arogyasnidhi.app.ui.screens.hospitals.HospitalFinderScreen
import com.arogyasnidhi.app.ui.screens.onboarding.OnboardingScreen
import com.arogyasnidhi.app.ui.screens.settings.SettingsScreen
import com.arogyasnidhi.app.ui.screens.splash.SplashScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        enterTransition = {
            fadeIn(animationSpec = tween(300)) +
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300))
        },
        exitTransition = {
            fadeOut(animationSpec = tween(300)) +
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300))
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(300)) +
                    slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300))
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(300)) +
                    slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300))
        }
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController = navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        composable(Screen.Signup.route) {
            SignupScreen(navController = navController)
        }
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(navController = navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(Screen.EligibilityQuiz.route) {
            EligibilityQuizScreen(navController = navController)
        }
        composable(Screen.EligibilityResult.route) {
            EligibilityResultScreen(navController = navController)
        }
        composable(Screen.AIAssistant.route) {
            AIAssistantScreen(navController = navController)
        }
        composable(Screen.HospitalFinder.route) {
            HospitalFinderScreen(navController = navController)
        }
        composable(Screen.DocumentTracker.route) {
            DocumentTrackerScreen(navController = navController)
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
    }
}