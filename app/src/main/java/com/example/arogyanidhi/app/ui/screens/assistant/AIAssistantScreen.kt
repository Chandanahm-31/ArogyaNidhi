package com.arogyasnidhi.app.ui.screens.assistant

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.arogyasnidhi.app.domain.model.ChatMessage
import com.arogyasnidhi.app.ui.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIAssistantScreen(
    navController: NavController,
    viewModel: AIAssistantViewModel = hiltViewModel()
) {
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val suggestedPrompts = listOf(
        "Which scheme suits BPL families?",
        "ಆಯುಷ್ಮಾನ್ ಭಾರತ್ ಯೋಜನೆ ಬಗ್ಗೆ ತಿಳಿಸಿ",
        "Documents for Ayushman Bharat?",
        "Find hospitals near Bengaluru"
    )

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            scope.launch { listState.animateScrollToItem(messages.size - 1) }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Brush.linearGradient(listOf(ArogyaAccentTeal, ArogyaAccentBlue)), CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Text("🤖", fontSize = 16.sp) }
                        Column {
                            Text("Arogya AI", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = TextOnDark)
                            Text("Online · Kannada + English", style = MaterialTheme.typography.labelSmall, color = ArogyaAccentTeal)
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = TextOnDark)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = ArogyaDeepBlue)
            )
        },
        bottomBar = {
            ChatInputBar(
                value = inputText,
                onValueChange = { inputText = it },
                isLoading = isLoading,
                onSend = {
                    if (inputText.isNotBlank()) {
                        viewModel.sendMessage(inputText)
                        inputText = ""
                    }
                }
            )
        },
        containerColor = ArogyaDeepBlue
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (messages.isEmpty()) {
                    item { WelcomeAISection(suggestedPrompts) { viewModel.sendMessage(it) } }
                }
                items(messages, key = { it.id }) { message ->
                    ChatBubble(message = message)
                }
                if (isLoading) {
                    item { TypingIndicator() }
                }
            }
        }
    }
}

@Composable
fun WelcomeAISection(prompts: List<String>, onPromptClick: (String) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text("👋", fontSize = 48.sp)
        Spacer(Modifier.height(8.dp))
        Text("Hi! I'm Arogya AI", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = TextOnDark)
        Text("Ask me about healthcare schemes, hospitals,\nor documents in Kannada or English.",
            style = MaterialTheme.typography.bodyMedium, color = TextOnDarkSecondary,
            modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(24.dp))
        Text("Try asking:", style = MaterialTheme.typography.labelMedium, color = TextOnDarkSecondary)
        Spacer(Modifier.height(12.dp))
        prompts.forEach { prompt ->
            SuggestedPromptChip(text = prompt, onClick = { onPromptClick(prompt) })
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun SuggestedPromptChip(text: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCard.copy(alpha = 0.5f)),
        border = BorderStroke(1.dp, GlassBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text, style = MaterialTheme.typography.bodySmall, color = TextOnDark, modifier = Modifier.weight(1f))
            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, tint = ArogyaAccentTeal, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(if (visible) 1f else 0f, tween(300), label = "ba")
    LaunchedEffect(Unit) { visible = true }

    Row(
        modifier = Modifier.fillMaxWidth().alpha(alpha),
        horizontalArrangement = if (message.isFromUser) Arrangement.End else Arrangement.Start
    ) {
        if (!message.isFromUser) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Brush.linearGradient(listOf(ArogyaAccentTeal, ArogyaAccentBlue)), CircleShape)
                    .align(Alignment.Bottom),
                contentAlignment = Alignment.Center
            ) { Text("🤖", fontSize = 14.sp) }
            Spacer(Modifier.width(8.dp))
        }

        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .background(
                    color = if (message.isFromUser) ArogyaAccentTeal else SurfaceCard,
                    shape = RoundedCornerShape(
                        topStart = 16.dp, topEnd = 16.dp,
                        bottomStart = if (message.isFromUser) 16.dp else 4.dp,
                        bottomEnd = if (message.isFromUser) 4.dp else 16.dp
                    )
                )
                .padding(12.dp)
        ) {
            Text(
                text = message.content,
                style = MaterialTheme.typography.bodyMedium,
                color = if (message.isFromUser) ArogyaDeepBlue else TextOnDark
            )
        }
    }
}

@Composable
fun TypingIndicator() {
    val infiniteTransition = rememberInfiniteTransition(label = "typing")
    val dot1 by infiniteTransition.animateFloat(0f, 1f, infiniteRepeatable(tween(600), RepeatMode.Reverse, StartOffset(0)), label = "d1")
    val dot2 by infiniteTransition.animateFloat(0f, 1f, infiniteRepeatable(tween(600), RepeatMode.Reverse, StartOffset(150)), label = "d2")
    val dot3 by infiniteTransition.animateFloat(0f, 1f, infiniteRepeatable(tween(600), RepeatMode.Reverse, StartOffset(300)), label = "d3")

    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(Brush.linearGradient(listOf(ArogyaAccentTeal, ArogyaAccentBlue)), CircleShape),
            contentAlignment = Alignment.Center
        ) { Text("🤖", fontSize = 14.sp) }

        Row(
            modifier = Modifier
                .background(SurfaceCard, RoundedCornerShape(12.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(dot1, dot2, dot3).forEach { alpha ->
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .alpha(0.3f + alpha * 0.7f)
                        .background(ArogyaAccentTeal, CircleShape)
                )
            }
        }
    }
}

@Composable
fun ChatInputBar(
    value: String,
    onValueChange: (String) -> Unit,
    isLoading: Boolean,
    onSend: () -> Unit
) {
    Surface(color = SurfaceMid, shadowElevation = 8.dp) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = { Text("Ask about healthcare...", color = TextOnDarkSecondary) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArogyaAccentTeal,
                    unfocusedBorderColor = GlassBorder,
                    focusedTextColor = TextOnDark,
                    unfocusedTextColor = TextOnDark,
                    focusedContainerColor = SurfaceCard.copy(alpha = 0.5f),
                    unfocusedContainerColor = SurfaceCard.copy(alpha = 0.3f)
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSend() }),
                maxLines = 3
            )
            FloatingActionButton(
                onClick = onSend,
                containerColor = if (value.isNotBlank() && !isLoading) ArogyaAccentTeal else SurfaceCard,
                contentColor = if (value.isNotBlank() && !isLoading) ArogyaDeepBlue else TextOnDarkSecondary,
                modifier = Modifier.size(48.dp),
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = ArogyaAccentTeal, strokeWidth = 2.dp)
                } else {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send")
                }
            }
        }
    }
}