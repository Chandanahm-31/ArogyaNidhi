package com.arogyasnidhi.app.ui.screens.eligibility

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.arogyasnidhi.app.ui.navigation.Screen
import com.arogyasnidhi.app.ui.theme.*

data class QuizQuestion(
    val id: String,
    val emoji: String,
    val question: String,
    val options: List<String>
)

@Composable
fun EligibilityQuizScreen(
    navController: NavController,
    viewModel: EligibilityViewModel = hiltViewModel()
) {
    val questions = listOf(
        QuizQuestion("income", "💰", "What is your annual household income?",
            listOf("Below ₹1 Lakh", "₹1–3 Lakhs", "₹3–5 Lakhs", "Above ₹5 Lakhs")),
        QuizQuestion("bpl", "📄", "Do you have a BPL (Below Poverty Line) card?",
            listOf("Yes, I have a BPL card", "No, I have APL card", "I have a Ration card only", "None of these")),
        QuizQuestion("family", "👨‍👩‍👧‍👦", "How many members are in your family?",
            listOf("1–2 members", "3–4 members", "5–6 members", "More than 6")),
        QuizQuestion("occupation", "💼", "What is your primary occupation?",
            listOf("Farmer", "Daily wage worker", "Small business", "Government/Private employee")),
        QuizQuestion("senior", "👴", "Does your family have a senior citizen (60+)?",
            listOf("Yes", "No")),
        QuizQuestion("district", "📍", "Which district do you live in?",
            listOf("Bengaluru Urban", "Mysuru", "Hubli-Dharwad", "Other Karnataka district"))
    )

    var currentStep by remember { mutableIntStateOf(0) }
    var answers by remember { mutableStateOf(mapOf<String, String>()) }
    var questionVisible by remember { mutableStateOf(true) }

    val progress by animateFloatAsState(
        targetValue = (currentStep + 1f) / questions.size,
        animationSpec = tween(500), label = "progress"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(ArogyaDeepBlue, Color(0xFF0A1F35))))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp).statusBarsPadding(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    if (currentStep > 0) currentStep-- else navController.popBackStack()
                }) {
                    Icon(Icons.Default.ArrowBack, null, tint = TextOnDark)
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        "Step ${currentStep + 1} of ${questions.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextOnDarkSecondary
                    )
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth().height(4.dp),
                        color = ArogyaAccentTeal,
                        trackColor = SurfaceCard
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Question
            AnimatedContent(
                targetState = currentStep,
                transitionSpec = {
                    slideInHorizontally { it } + fadeIn() togetherWith
                            slideOutHorizontally { -it } + fadeOut()
                }, label = "question"
            ) { step ->
                val q = questions[step]
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(q.emoji, fontSize = 56.sp)
                    Spacer(Modifier.height(20.dp))
                    Text(
                        q.question,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = TextOnDark,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(32.dp))

                    q.options.forEach { option ->
                        val isSelected = answers[q.id] == option
                        Card(
                            onClick = {
                                answers = answers + (q.id to option)
                                if (currentStep < questions.size - 1) {
                                    currentStep++
                                } else {
                                    viewModel.submitAnswers(answers)
                                    navController.navigate(Screen.EligibilityResult.route)
                                }
                            },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) ArogyaAccentTeal.copy(alpha = 0.2f) else SurfaceCard.copy(alpha = 0.5f)
                            ),
                            border = if (isSelected) BorderStroke(1.5.dp, ArogyaAccentTeal) else BorderStroke(1.dp, GlassBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    option,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (isSelected) ArogyaAccentTeal else TextOnDark,
                                    modifier = Modifier.weight(1f)
                                )
                                if (isSelected) {
                                    Icon(Icons.Default.CheckCircle, null, tint = ArogyaAccentTeal, modifier = Modifier.size(20.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}