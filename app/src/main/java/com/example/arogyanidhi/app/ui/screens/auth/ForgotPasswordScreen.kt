package com.arogyasnidhi.app.ui.screens.auth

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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.arogyasnidhi.app.ui.theme.*

@Composable
fun ForgotPasswordScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var isSubmitted by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()
        .background(Brush.verticalGradient(listOf(ArogyaDeepBlue, Color(0xFF0A1F35))))) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(80.dp))
            IconButton(onClick = { navController.popBackStack() }, modifier = Modifier.align(Alignment.Start)) {
                Icon(Icons.Default.ArrowBack, null, tint = TextOnDark)
            }

            Spacer(Modifier.height(24.dp))

            if (!isSubmitted) {
                Text("🔐", fontSize = 56.sp)
                Spacer(Modifier.height(16.dp))
                Text("Forgot Password", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = TextOnDark)
                Text("Enter your email to receive a reset link",
                    style = MaterialTheme.typography.bodyMedium, color = TextOnDarkSecondary, textAlign = TextAlign.Center)
                Spacer(Modifier.height(32.dp))
                ArogyaTextField(email, { email = it }, "Email Address", Icons.Default.Email,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
                Spacer(Modifier.height(24.dp))
                Button(
                    onClick = { isSubmitted = true },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    enabled = email.contains("@"),
                    colors = ButtonDefaults.buttonColors(containerColor = ArogyaAccentTeal),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Send Reset Link", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = ArogyaDeepBlue)
                }
            } else {
                Text("✅", fontSize = 56.sp)
                Spacer(Modifier.height(16.dp))
                Text("Email Sent!", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = TextOnDark)
                Text("Check your inbox at $email\nfor a password reset link.",
                    style = MaterialTheme.typography.bodyMedium, color = TextOnDarkSecondary, textAlign = TextAlign.Center)
                Spacer(Modifier.height(32.dp))
                Button(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ArogyaAccentTeal),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Back to Login", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = ArogyaDeepBlue)
                }
            }
        }
    }
}