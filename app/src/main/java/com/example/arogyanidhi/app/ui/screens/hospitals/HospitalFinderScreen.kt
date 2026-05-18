package com.arogyasnidhi.app.ui.screens.hospitals

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.arogyasnidhi.app.domain.model.Hospital
import com.arogyasnidhi.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HospitalFinderScreen(
    navController: NavController,
    viewModel: HospitalViewModel = hiltViewModel()
) {
    val hospitals by viewModel.hospitals.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    val focusManager = LocalFocusManager.current
    val filters = listOf("All", "Government", "Emergency", "Empaneled")

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(ArogyaDeepBlue).statusBarsPadding()) {
                CenterAlignedTopAppBar(
                    title = { Text("Find Hospitals", color = TextOnDark, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, null, tint = TextOnDark)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = ArogyaDeepBlue)
                )
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it; viewModel.search(it) },
                    placeholder = { Text("Search by district or name...", color = TextOnDarkSecondary) },
                    leadingIcon = { Icon(Icons.Default.Search, null, tint = ArogyaAccentTeal) },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { searchQuery = ""; viewModel.search("") }) {
                                Icon(Icons.Default.Clear, null, tint = TextOnDarkSecondary)
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ArogyaAccentTeal,
                        unfocusedBorderColor = GlassBorder,
                        focusedTextColor = TextOnDark,
                        unfocusedTextColor = TextOnDark,
                        focusedContainerColor = SurfaceCard.copy(alpha = 0.5f),
                        unfocusedContainerColor = SurfaceCard.copy(alpha = 0.3f)
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                    singleLine = true
                )
                // Filter chips
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    filters.forEach { filter ->
                        FilterChip(
                            selected = selectedFilter == filter,
                            onClick = { selectedFilter = filter; viewModel.applyFilter(filter) },
                            label = { Text(filter) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ArogyaAccentTeal,
                                selectedLabelColor = ArogyaDeepBlue,
                                containerColor = SurfaceCard.copy(alpha = 0.5f),
                                labelColor = TextOnDark
                            )
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
        },
        containerColor = ArogyaDeepBlue
    ) { padding ->
        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ArogyaAccentTeal)
            }
        } else if (hospitals.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🏥", fontSize = 48.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("No hospitals found", color = TextOnDark, style = MaterialTheme.typography.titleMedium)
                    Text("Try a different district", color = TextOnDarkSecondary, style = MaterialTheme.typography.bodyMedium)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(hospitals, key = { it.id }) { hospital ->
                    HospitalCard(hospital = hospital)
                }
            }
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

@Composable
fun HospitalCard(hospital: Hospital) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCard.copy(alpha = 0.5f)),
        border = BorderStroke(1.dp, GlassBorder)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            Brush.linearGradient(
                                if (hospital.isEmergency) listOf(ErrorRed, Color(0xFFFF6B6B))
                                else listOf(ArogyaAccentTeal, ArogyaAccentBlue)
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(if (hospital.isEmergency) "🚨" else "🏥", fontSize = 22.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(hospital.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = TextOnDark)
                    Text(hospital.district, style = MaterialTheme.typography.bodySmall, color = TextOnDarkSecondary)
                }
                Column(horizontalAlignment = Alignment.End) {
                    if (hospital.distanceKm > 0) {
                        Text("${String.format("%.1f", hospital.distanceKm)} km",
                            style = MaterialTheme.typography.labelMedium, color = ArogyaAccentTeal)
                    }
                    Row {
                        repeat(hospital.rating.toInt()) {
                            Text("⭐", fontSize = 10.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            Text(hospital.address, style = MaterialTheme.typography.bodySmall, color = TextOnDarkSecondary)

            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (hospital.isGovernment) Chip("Govt", ArogyaAccentTeal)
                if (hospital.isEmpaneled) Chip("Empaneled", ArogyaGold)
                if (hospital.isEmergency) Chip("Emergency", ErrorRed)
            }

            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, ArogyaAccentTeal)
                ) {
                    Icon(Icons.Default.Phone, null, tint = ArogyaAccentTeal, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Call", color = ArogyaAccentTeal, style = MaterialTheme.typography.labelMedium)
                }
                Button(
                    onClick = {},
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ArogyaAccentTeal)
                ) {
                    Icon(Icons.Default.Map, null, tint = ArogyaDeepBlue, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Directions", color = ArogyaDeepBlue, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}