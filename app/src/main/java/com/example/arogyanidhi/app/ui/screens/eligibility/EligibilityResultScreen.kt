package com.arogyasnidhi.app.ui.screens.eligibility

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.arogyasnidhi.app.domain.engine.EligibilityConfidence
import com.arogyasnidhi.app.domain.engine.EligibilityResult
import com.arogyasnidhi.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EligibilityResultScreen(
    navController: NavController,
    viewModel: EligibilityViewModel = hiltViewModel()
) {
    val results by viewModel.results.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Your Results", color = TextOnDark, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null, tint = TextOnDark)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = ArogyaDeepBlue)
            )
        },
        containerColor = ArogyaDeepBlue
    ) { padding ->
        if (results.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔍", fontSize = 48.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("No results yet", color = TextOnDark, style = MaterialTheme.typography.titleMedium)
                    Text("Complete the quiz to see your eligible schemes", color = TextOnDarkSecondary,
                        style = MaterialTheme.typography.bodyMedium)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = ArogyaAccentTeal.copy(alpha = 0.15f))
                    ) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("🎉", fontSize = 32.sp)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("${results.size} Schemes Found!",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextOnDark)
                                Text("Based on your profile", style = MaterialTheme.typography.bodySmall, color = TextOnDarkSecondary)
                            }
                        }
                    }
                }
                items(results) { result -> EligibilityResultCard(result = result) }
            }
        }
    }
}

@Composable
fun EligibilityResultCard(result: EligibilityResult) {
    val (color, label) = when (result.confidence) {
        EligibilityConfidence.HIGH -> ArogyaAccentTeal to "High Match"
        EligibilityConfidence.MEDIUM -> ArogyaGold to "Medium Match"
        EligibilityConfidence.LOW -> ArogyaAccentBlue to "Low Match"
        EligibilityConfidence.NOT_ELIGIBLE -> ErrorRed to "Not Eligible"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCard.copy(alpha = 0.5f)),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(result.scheme.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextOnDark, modifier = Modifier.weight(1f))
                Chip(label = label, color = color)
            }
            Spacer(Modifier.height(8.dp))
            Text(result.scheme.description,
                style = MaterialTheme.typography.bodySmall,
                color = TextOnDarkSecondary)
            Spacer(Modifier.height(12.dp))

            // Coverage amount
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.HealthAndSafety, null, tint = ArogyaAccentTeal, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Coverage: ₹${String.format("%,.0f", result.scheme.maxCoverageAmount)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = ArogyaAccentTeal)
            }

            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { result.eligibilityScore },
                modifier = Modifier.fillMaxWidth().height(6.dp),
                color = color,
                trackColor = SurfaceDark
            )
            Text("${(result.eligibilityScore * 100).toInt()}% match",
                style = MaterialTheme.typography.labelSmall,
                color = TextOnDarkSecondary)
        }
    }
}

@Composable
fun Chip(label: String, color: Color) {
    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.15f), RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = color, fontWeight = FontWeight.SemiBold)
    }
}