package com.arogyasnidhi.app.ui.screens.auth

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.arogyasnidhi.app.ui.navigation.Screen
import com.arogyasnidhi.app.ui.theme.*

@Composable
fun SignupScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.signupState.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val passwordStrength = when {
        password.length < 6 -> 0
        password.length < 8 -> 1
        password.any { it.isDigit() } && password.any { it.isUpperCase() } -> 3
        else -> 2
    }
    val strengthColor = listOf(ErrorRed, WarningAmber, ArogyaGold, ArogyaAccentTeal)[passwordStrength]
    val strengthLabel = listOf("Too short", "Weak", "Good", "Strong")[passwordStrength]

    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) navController.navigate(Screen.Dashboard.route) {
            popUpTo(Screen.Signup.route) { inclusive = true }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
            .background(Brush.verticalGradient(listOf(ArogyaDeepBlue, Color(0xFF0A1F35))))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(60.dp))

            Text("Create Account", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = TextOnDark)
            Text("Join Arogya Nidhi family", style = MaterialTheme.typography.bodyMedium, color = TextOnDarkSecondary)

            Spacer(Modifier.height(32.dp))

            ArogyaTextField(name, { name = it }, "Full Name", Icons.Default.Person)
            Spacer(Modifier.height(12.dp))
            ArogyaTextField(email, { email = it }, "Email", Icons.Default.Email,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
            Spacer(Modifier.height(12.dp))
            ArogyaTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                leadingIcon = Icons.Default.Lock,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            null, tint = TextOnDarkSecondary)
                    }
                }
            )

            if (password.isNotBlank()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(3) { i ->
                        Box(
                            modifier = Modifier.weight(1f).height(4.dp).background(
                                if (i < passwordStrength) strengthColor else SurfaceCard,
                                RoundedCornerShape(2.dp)
                            )
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                    Text(strengthLabel, style = MaterialTheme.typography.labelSmall, color = strengthColor)
                }
            }

            Spacer(Modifier.height(12.dp))
            ArogyaTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = "Confirm Password",
                leadingIcon = Icons.Default.LockOpen,
                visualTransformation = PasswordVisualTransformation(),
                isError = confirmPassword.isNotBlank() && confirmPassword != password,
                errorMessage = "Passwords don't match"
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { viewModel.signup(name, email, password) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = name.isNotBlank() && email.isNotBlank() && password.length >= 6 && password == confirmPassword && !state.isLoading,
                colors = ButtonDefaults.buttonColors(containerColor = ArogyaAccentTeal),
                shape = RoundedCornerShape(16.dp)
            ) {
                if (state.isLoading) CircularProgressIndicator(modifier = Modifier.size(20.dp), color = ArogyaDeepBlue, strokeWidth = 2.dp)
                else Text("Create Account", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = ArogyaDeepBlue)
            }

            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Already have an account? ", color = TextOnDarkSecondary, fontSize = 14.sp)
                TextButton(onClick = { navController.popBackStack() }) {
                    Text("Sign In", color = ArogyaAccentTeal, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                }
            }
            Spacer(Modifier.height(40.dp))
        }
    }
}