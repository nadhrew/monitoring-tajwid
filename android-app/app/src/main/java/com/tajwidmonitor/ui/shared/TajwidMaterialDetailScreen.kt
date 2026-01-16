package com.tajwidmonitor.ui.shared

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.tajwidmonitor.ui.components.TajwidVideoPlayer
import com.tajwidmonitor.data.api.Material

/**
 * Screen to display details of a specific Tajwid material
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TajwidMaterialDetailScreen(
    materialId: Long,
    onNavigateBack: () -> Unit,
    viewModel: TajwidMaterialsViewModel = androidx.hilt.navigation.compose.hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    // Find material from existing list or fetch detail
    // For simplicity, we'll look it up from the list in this quick implementation,
    // assuming the list was loaded. In a full implementation, we might fetch by ID.
    val material = uiState.materials.find { it.id == materialId }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(material?.title ?: "Detail Materi") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (material == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text("Materi tidak ditemukan")
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                // Video/Image Player Config
                if (material.mediaUrl != null) {
                    TajwidVideoPlayer(
                        videoUrl = material.mediaUrl,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    )
                }
                
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = material.category?.uppercase() ?: "UMUM",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = material.title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = material.content ?: "Tidak ada deskripsi",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}
