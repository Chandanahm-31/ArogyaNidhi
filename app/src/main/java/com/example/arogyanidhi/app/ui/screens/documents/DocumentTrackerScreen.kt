package com.arogyasnidhi.app.ui.screens.documents

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.arogyasnidhi.app.ui.theme.*

data class DocumentItem(
    val id: String,
    val name: String,
    val nameKannada: String,
    val description: String,
    val isRequired: Boolean,
    var isUploaded: Boolean,
    val relatedSchemes: List<String>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentTrackerScreen(
    navController: NavController,
    viewModel: DocumentViewModel = hiltViewModel()
) {
    val documents by viewModel.documents.collectAsStateWithLifecycle()
    val uploadedCount = documents.count { it.isUploaded }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Documents", color = TextOnDark, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null, tint = TextOnDark)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.PictureAsPdf, null, tint = ArogyaAccentTeal)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = ArogyaDeepBlue)
            )
        },
        containerColor = ArogyaDeepBlue
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                // Progress card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceCard.copy(alpha = 0.5f))
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Document Progress", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold), color = TextOnDark)
                            Text("$uploadedCount/${documents.size}", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ArogyaAccentTeal)
                        }
                        Spacer(Modifier.height(12.dp))
                        val progress by animateFloatAsState(
                            targetValue = if (documents.isEmpty()) 0f else uploadedCount.toFloat() / documents.size,
                            animationSpec = tween(800), label = "doc_progress"
                        )
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.fillMaxWidth().height(8.dp),
                            color = ArogyaAccentTeal,
                            trackColor = SurfaceDark
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            if (uploadedCount == documents.size) "✅ All documents ready!" else "${documents.size - uploadedCount} documents pending",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (uploadedCount == documents.size) ArogyaAccentTeal else ArogyaGold
                        )
                    }
                }
            }

            items(documents, key = { it.id }) { doc ->
                DocumentItemCard(
                    document = doc,
                    onToggle = { viewModel.toggleDocument(doc.id) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentItemCard(document: DocumentItem, onToggle: () -> Unit) {
    val checkColor by animateColorAsState(
        targetValue = if (document.isUploaded) ArogyaAccentTeal else TextOnDarkSecondary,
        animationSpec = tween(300), label = "doc_color"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (document.isUploaded) ArogyaAccentTeal.copy(alpha = 0.08f) else SurfaceCard.copy(alpha = 0.5f)
        ),
        border = BorderStroke(1.dp, if (document.isUploaded) ArogyaAccentTeal.copy(alpha = 0.3f) else GlassBorder)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggle) {
                Icon(
                    imageVector = if (document.isUploaded) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = checkColor,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(document.name,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = if (document.isUploaded) TextOnDark else TextOnDark)
                    if (document.isRequired) {
                        Spacer(Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .background(ErrorRed.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                                .padding(horizontal = 4.dp, vertical = 1.dp)
                        ) {
                            Text("Required", style = MaterialTheme.typography.labelSmall, color = ErrorRed, fontSize = 9.sp)
                        }
                    }
                }
                Text(document.nameKannada, style = MaterialTheme.typography.bodySmall, color = TextOnDarkSecondary)
                Text(document.description, style = MaterialTheme.typography.bodySmall, color = TextOnDarkSecondary.copy(alpha = 0.7f))
            }
            if (!document.isUploaded) {
                IconButton(onClick = onToggle) {
                    Icon(Icons.Default.Upload, null, tint = ArogyaAccentBlue, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}