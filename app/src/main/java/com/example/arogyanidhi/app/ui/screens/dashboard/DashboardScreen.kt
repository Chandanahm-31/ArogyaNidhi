package com.arogyasnidhi.app.ui.screens.dashboard

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.arogyasnidhi.app.ui.navigation.Screen
import com.arogyasnidhi.app.ui.theme.*

data class FeatureCard(
    val title: String,
    val subtitle: String,
    val icon: String,
    val gradientStart: Color,
    val gradientEnd: Color,
    val route: String
)

@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val userName by viewModel.userName.collectAsStateWithLifecycle(initialValue = "Friend")
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = { ArogyaBottomBar(selectedTab) { selectedTab = it } },
        containerColor = ArogyaDeepBlue
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(listOf(ArogyaDeepBlue, Color(0xFF0A1F35), ArogyaDeepBlue))
                ),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item { DashboardHeader(userName = userName) }
            item { HealthSummaryCard() }
            item { FeaturesGrid(navController = navController) }
            item { QuickAccessSection(navController = navController) }
        }
    }
}

@Composable
fun DashboardHeader(userName: String) {
    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(if (visible) 1f else 0f, tween(500), label = "h")
    val offset by animateFloatAsState(if (visible) 0f else (-20f), tween(500, easing = EaseOutCubic), label = "ho")
    LaunchedEffect(Unit) { visible = true }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 56.dp, bottom = 16.dp)
            .alpha(alpha)
            .offset(y = offset.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Good Morning 🌿", style = MaterialTheme.typography.bodyMedium, color = TextOnDarkSecondary)
            Text(
                userName,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = TextOnDark
            )
        }
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(
                    Brush.linearGradient(listOf(ArogyaAccentTeal, ArogyaAccentBlue)),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(userName.take(1).uppercase(), fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

@Composable
fun HealthSummaryCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 24.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(listOf(ArogyaAccentTeal.copy(alpha = 0.8f), ArogyaAccentBlue)),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(20.dp)
        ) {
            Column {
                Text("Your Health Summary", style = MaterialTheme.typography.titleMedium, color = Color.White.copy(alpha = 0.8f))
                Spacer(Modifier.height(8.dp))
                Text("3 Schemes Available", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    SummaryChip("2 Documents", "Pending")
                    SummaryChip("1 Hospital", "Nearby")
                }
            }
        }
    }
}

@Composable
fun SummaryChip(value: String, label: String) {
    Column(
        modifier = Modifier
            .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(value, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.7f))
    }
}

@Composable
fun FeaturesGrid(navController: NavController) {
    val features = listOf(
        FeatureCard("Eligibility Check", "Find your schemes", "✅", GradientStart, GradientEnd, Screen.EligibilityQuiz.route),
        FeatureCard("AI Assistant", "Ask anything", "🤖", ArogyaAccentTeal, ArogyaAccentBlue, Screen.AIAssistant.route),
        FeatureCard("Hospitals", "Find nearby", "🏥", GradientWarmStart, GradientWarmEnd, Screen.HospitalFinder.route),
        FeatureCard("Documents", "Track checklist", "📋", ArogyaSoftGreen, ArogyaAccentTeal, Screen.DocumentTracker.route),
        FeatureCard("Emergency", "Quick help", "🚨", ErrorRed, Color(0xFFFF6B6B), Screen.HospitalFinder.route),
        FeatureCard("Settings", "Preferences", "⚙️", GradientGoldStart, ArogyaGold, Screen.Settings.route)
    )

    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Text(
            "Features",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            color = TextOnDark,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        features.chunked(2).forEachIndexed { rowIndex, row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(bottom = 12.dp)) {
                row.forEachIndexed { colIndex, feature ->
                    FeatureGridCard(
                        feature = feature,
                        animationDelay = (rowIndex * 2 + colIndex) * 80,
                        modifier = Modifier.weight(1f),
                        onClick = { navController.navigate(feature.route) }
                    )
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun FeatureGridCard(
    feature: FeatureCard,
    animationDelay: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (visible) 1f else 0.85f, tween(400, animationDelay, EaseOutBack), label = "sc")
    val alpha by animateFloatAsState(if (visible) 1f else 0f, tween(400, animationDelay), label = "al")
    LaunchedEffect(Unit) { visible = true }

    Card(
        onClick = onClick,
        modifier = modifier.aspectRatio(1f).scale(scale).alpha(alpha),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(feature.gradientStart.copy(alpha = 0.15f), feature.gradientEnd.copy(alpha = 0.08f)),
                        start = Offset.Zero,
                        end = Offset(400f, 400f)
                    ),
                    shape = RoundedCornerShape(20.dp)
                )
                .border(1.dp, GlassBorder, RoundedCornerShape(20.dp))
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            Brush.linearGradient(listOf(feature.gradientStart.copy(alpha = 0.25f), feature.gradientEnd.copy(alpha = 0.15f))),
                            shape = RoundedCornerShape(14.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(feature.icon, fontSize = 22.sp)
                }
                Column {
                    Text(feature.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = TextOnDark)
                    Text(feature.subtitle, style = MaterialTheme.typography.bodySmall, color = TextOnDarkSecondary)
                }
            }
        }
    }
}

@Composable
fun QuickAccessSection(navController: NavController) {
    Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)) {
        Text(
            "Quick Actions",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            color = TextOnDark,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        QuickActionItem("🗣️ Ask AI about Ayushman Bharat", ArogyaAccentTeal) {
            navController.navigate(Screen.AIAssistant.route)
        }
        Spacer(Modifier.height(8.dp))
        QuickActionItem("📍 Find hospitals in my district", ArogyaAccentBlue) {
            navController.navigate(Screen.HospitalFinder.route)
        }
    }
}

@Composable
fun QuickActionItem(text: String, accentColor: Color, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCard.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text, style = MaterialTheme.typography.bodyMedium, color = TextOnDark, modifier = Modifier.weight(1f))
            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = accentColor, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
fun ArogyaBottomBar(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    val tabs = listOf(
        Triple("Home", Icons.Default.Home, 0),
        Triple("Schemes", Icons.Default.HealthAndSafety, 1),
        Triple("AI Chat", Icons.Default.SmartToy, 2),
        Triple("Hospitals", Icons.Default.LocalHospital, 3),
        Triple("Profile", Icons.Default.Person, 4)
    )

    NavigationBar(
        containerColor = SurfaceMid,
        tonalElevation = 8.dp
    ) {
        tabs.forEach { (label, icon, index) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onTabSelected(index) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ArogyaAccentTeal,
                    selectedTextColor = ArogyaAccentTeal,
                    unselectedIconColor = TextOnDarkSecondary,
                    unselectedTextColor = TextOnDarkSecondary,
                    indicatorColor = ArogyaAccentTeal.copy(alpha = 0.15f)
                )
            )
        }
    }
}