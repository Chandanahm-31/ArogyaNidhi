package com.arogyasnidhi.app.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object ForgotPassword : Screen("forgot_password")
    object Dashboard : Screen("dashboard")
    object EligibilityQuiz : Screen("eligibility_quiz")
    object EligibilityResult : Screen("eligibility_result")
    object AIAssistant : Screen("ai_assistant")
    object HospitalFinder : Screen("hospital_finder")
    object HospitalDetail : Screen("hospital_detail/{hospitalId}") {
        fun createRoute(id: String) = "hospital_detail/$id"
    }
    object DocumentTracker : Screen("document_tracker")
    object Settings : Screen("settings")
    object Profile : Screen("profile")
}