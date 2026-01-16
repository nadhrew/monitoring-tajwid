package com.tajwidmonitor.ui.guru

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.tajwidmonitor.R
import com.tajwidmonitor.data.model.Halaqoh
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape

import androidx.compose.ui.input.nestedscroll.nestedScroll

/**
 * Halaqoh List Screen for Guru
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalaqohListScreen(
    viewModel: HalaqohListViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToDetail: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    
    var showCreateDialog by remember { mutableStateOf(false) }
    
    // Pull to Refresh State
    val pullRefreshState = androidx.compose.material3.pulltorefresh.rememberPullToRefreshState()
    
    if (pullRefreshState.isRefreshing) {
        LaunchedEffect(true) {
            viewModel.loadHalaqohs()
        }
    }
    
    val lifecycleOwner = androidx.compose.ui.platform.LocalLifecycleOwner.current
    
    DisposableEffect(lifecycleOwner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                viewModel.loadHalaqohs()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    LaunchedEffect(uiState.isLoading) {
        if (!uiState.isLoading) {
            pullRefreshState.endRefresh()
        }
    }
    
    // Handle messages
    LaunchedEffect(uiState.message) {
        if (uiState.message != null) {
            // Toast or Snackbar could go here, for now just clear it
            viewModel.clearMessage()
            showCreateDialog = false 
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.halaqoh_my),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            // Allow creating if less than 3
            if (uiState.halaqohList.size < 3) {
                TajwidFAB(
                    onClick = { showCreateDialog = true },
                    icon = Icons.Default.Add,
                    text = "Buat Halaqoh"
                )
            }
        }
    ) { paddingValues ->
    
        if (showCreateDialog) {
            CreateHalaqohDialog(
                onDismiss = { 
                    showCreateDialog = false 
                    viewModel.clearError()
                },
                onSubmit = { name, desc, sched ->
                    viewModel.createHalaqoh(name, desc, sched)
                },
                isLoading = uiState.isLoading,
                error = uiState.error
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .nestedScroll(pullRefreshState.nestedScrollConnection)
        ) {
            if (uiState.isLoading && uiState.halaqohList.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Greeting
                    item {
                        Text(
                            text = "Assalamualaikum, Ustadz!",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Kelola halaqoh dan pantau perkembangan santri Anda.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    }
                    
                    // Limit warning if at max
                    if (uiState.halaqohList.size >= 3) {
                        item {
                            LimitWarningCard()
                        }
                    }
                    
                    // Empty state
                    if (uiState.halaqohList.isEmpty() && !uiState.isLoading) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Belum ada halaqoh. Buat sekarang!",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    
                    // Halaqoh cards
                    items(uiState.halaqohList) { halaqoh ->
                        HalaqohCard(
                            halaqoh = halaqoh,
                            onClick = { onNavigateToDetail(halaqoh.id) },
                            onCopyCode = { /* TODO: Clipboard */ },
                            onRefreshCode = { /* Code refreshed inside details usually */ }
                        )
                    }
                }
            }
            
            // Pull to refresh container
            androidx.compose.material3.pulltorefresh.PullToRefreshContainer(
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
            
            // Error handling (only if dialog is not shown, or for list errors)
            if (uiState.error != null && !showCreateDialog) {
                // Display error (e.g., Snackbar)
                Text(
                    text = uiState.error!!,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateHalaqohDialog(
    onDismiss: () -> Unit,
    onSubmit: (String, String, String) -> Unit,
    isLoading: Boolean,
    error: String? = null
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    
    // Schedules State
    val days = listOf("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Ahad")
    var schedules by remember { mutableStateOf(listOf(Pair("Senin", "16:00"))) }
    
    var showTimePickerForIndex by remember { mutableStateOf<Int?>(null) }
    val timeState = rememberTimePickerState(initialHour = 16, initialMinute = 0)
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Buat Halaqoh Baru") },
        text = {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                item {
                    if (error != null) {
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        )
                    }
                    
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Nama Halaqoh") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Deskripsi (Opsional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Jadwal",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                items(schedules.size) { index ->
                    val schedule = schedules[index]
                    var expandedDay by remember { mutableStateOf(false) }
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Day Selector
                        Box(modifier = Modifier.weight(1f)) {
                            OutlinedTextField(
                                value = schedule.first,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Hari") },
                                trailingIcon = {
                                    Icon(Icons.Default.ArrowDropDown, "Select Day")
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .clickable { expandedDay = true }
                            )
                            
                            DropdownMenu(
                                expanded = expandedDay,
                                onDismissRequest = { expandedDay = false }
                            ) {
                                days.forEach { day ->
                                    DropdownMenuItem(
                                        text = { Text(day) },
                                        onClick = {
                                            schedules = schedules.toMutableList().apply {
                                                this[index] = Pair(day, schedule.second)
                                            }
                                            expandedDay = false
                                        }
                                    )
                                }
                            }
                        }
                        
                        // Time Selector
                        Box(modifier = Modifier.weight(1f)) {
                            OutlinedTextField(
                                value = schedule.second,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Jam") },
                                trailingIcon = {
                                    Icon(Icons.Default.AccessTime, "Select Time")
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .clickable { showTimePickerForIndex = index }
                            )
                        }
                        
                        // Remove button
                        if (schedules.size > 1) {
                            IconButton(
                                onClick = {
                                    schedules = schedules.toMutableList().apply { removeAt(index) }
                                }
                            ) {
                                Icon(
                                    Icons.Outlined.Delete,
                                    contentDescription = "Remove Schedule",
                                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }
                
                item {
                    TextButton(
                        onClick = {
                            schedules = schedules + Pair("Senin", "16:00")
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Tambah Jadwal")
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { 
                    val scheduleString = schedules.joinToString("; ") { "${it.first}, ${it.second}" }
                    onSubmit(name, description, scheduleString) 
                },
                enabled = name.isNotBlank() && !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Buat")
                }
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                enabled = !isLoading
            ) {
                Text("Batal")
            }
        }
    )

    if (showTimePickerForIndex != null) {
        AlertDialog(
            onDismissRequest = { showTimePickerForIndex = null },
            confirmButton = {
                TextButton(onClick = { 
                    val formattedTime = String.format("%02d:%02d", timeState.hour, timeState.minute)
                    schedules = schedules.toMutableList().apply {
                        this[showTimePickerForIndex!!] = Pair(this[showTimePickerForIndex!!].first, formattedTime)
                    }
                    showTimePickerForIndex = null 
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePickerForIndex = null }) {
                    Text("Batal")
                }
            },
            text = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    TimePicker(state = timeState)
                }
            }
        )
    }
}

@Composable
fun LimitWarningCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.Warning,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = stringResource(R.string.halaqoh_limit_warning),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    ),
                    color = MaterialTheme.colorScheme.error
                )
                Text(
                    text = "Maksimal 3 halaqoh untuk akun Basic.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
private fun HalaqohCard(
    halaqoh: Halaqoh,
    onClick: () -> Unit,
    onCopyCode: () -> Unit,
    onRefreshCode: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        // Gradient Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .background(
                    androidx.compose.ui.graphics.Brush.horizontalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                )
        ) {
            // Pattern Overlay (Simulated with some transparency circles or just clean)
            // For now, keep it clean with an Icon
             Box(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                contentAlignment = Alignment.BottomStart
            ) {
                Icon(
                    imageVector = Icons.Outlined.Mosque,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f),
                    modifier = Modifier.size(64.dp).align(Alignment.CenterEnd)
                )

                Text(
                    text = halaqoh.name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    ),
                    maxLines = 2
                )
            }
        }
        
        Column(modifier = Modifier.padding(16.dp)) {
            
            // Info Row with improved styling
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                InfoChip(
                    icon = Icons.Outlined.People,
                    text = "${halaqoh.studentsCount ?: 0} Santri",
                    color = MaterialTheme.colorScheme.primary
                )
                
                if (!halaqoh.schedule.isNullOrBlank()) {
                    Spacer(modifier = Modifier.width(8.dp))
                    InfoChip(
                        icon = Icons.Outlined.Schedule,
                        text = halaqoh.schedule.split(';').firstOrNull() ?: "", // Show first schedule
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Access Code Section - Modernized
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
                    .padding(vertical = 12.dp, horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.halaqoh_code).uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 1.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = halaqoh.code,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 3.sp
                        ),
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                
                // Optional: visual indicator of copy (icon only)
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.size(20.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Action Button
            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
            ) {
                Text(
                    text = stringResource(R.string.halaqoh_view_detail),
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun InfoChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    color: androidx.compose.ui.graphics.Color
) {
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(full),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = color
            )
        }
    }
}

// Helper for RoundedCornerShape(50) -> Circle
val full = 50.dp
