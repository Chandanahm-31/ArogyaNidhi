package com.arogyasnidhi.app.ui.screens.splash

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.arogyasnidhi.app.data.preferences.UserPreferences
import com.arogyasnidhi.app.ui.navigation.Screen
import com.arogyasnidhi.app.ui.theme.*
import kotlinx.coroutines.delay
import javax.inject.Inject
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsState(initial = false)
    val hasSeenOnboarding by viewModel.hasSeenOnboarding.collectAsState(initial = false)

    // Animation states
    var startAnimation by remember { mutableStateOf(false) }
    val logoAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(800, easing = EaseOutCubic), label = "logoAlpha"
    )
    val logoScale by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.6f,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 200f), label = "logoScale"
    )
    val taglineAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(600, delayMillis = 500, easing = EaseOutCubic), label = "taglineAlpha"
    )
    val taglineOffset by animateFloatAsState(
        targetValue = if (startAnimation) 0f else 30f,
        animationSpec = tween(600, delayMillis = 500, easing = EaseOutCubic), label = "taglineOffset"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2800)
        val destination = when {
            !hasSeenOnboarding -> Screen.Onboarding.route
            !isLoggedIn -> Screen.Login.route
            else -> Screen.Dashboard.route
        }
        navController.navigate(destination) {
            popUpTo(Screen.Splash.route) { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(ArogyaMidBlue, ArogyaDeepBlue, Color(0xFF060D1A)),
                    center = Offset(0.5f, 0.4f),
                    radius = 1200f
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Atmospheric glow
        Box(
            modifier = Modifier
                .size(300.dp)
                .alpha(0.15f)
                .background(
                    Brush.radialGradient(listOf(ArogyaAccentTeal, Color.Transparent)),
                    shape = androidx.compose.foundation.shape.CircleShape
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo mark
            Box(
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha)
                    .size(90.dp)
                    .background(
                        Brush.linearGradient(listOf(ArogyaAccentTeal, ArogyaAccentBlue)),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "✦", fontSize = 40.sp, color = Color.White
                )
            }

            Spacer(Modifier.height(24.dp))

            // App name
            Text(
                text = "Arogya Nidhi",
                modifier = Modifier.alpha(logoAlpha),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-0.5).sp
                ),
                color = TextOnDark
            )

            Spacer(Modifier.height(8.dp))

            // Tagline
            Text(
                text = "ಆರೋಗ್ಯ ನಿಧಿ · Healthcare for Every Family",
                modifier = Modifier
                    .alpha(taglineAlpha)
                    .offset(y = taglineOffset.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = TextOnDarkSecondary
            )
        }

        // Bottom tagline
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
                .alpha(taglineAlpha)
        ) {
            Text(
                text = "Powered by Anthropic AI",
                style = MaterialTheme.typography.labelSmall,
                color = TextOnDarkSecondary.copy(alpha = 0.5f)
            )
        }
    }
}