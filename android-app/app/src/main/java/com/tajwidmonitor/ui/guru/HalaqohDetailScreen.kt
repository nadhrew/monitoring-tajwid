package com.tajwidmonitor.ui.guru

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape

/**
 * Halaqoh Detail Screen for Guru
 * Based on: stitch_login_screen (6)/code.html
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalaqohDetailScreen(
    onNavigateBack: () -> Unit,
    onNavigateToCreateTask: (Long) -> Unit,
    onNavigateToChat: (Long) -> Unit,
    viewModel: HalaqohViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current
    val halaqoh = uiState.halaqoh
    val halaqohId = halaqoh?.id ?: 0L

    // Real data
    val halaqohName = halaqoh?.name ?: "Loading..."
    val halaqohCode = halaqoh?.code ?: "..."
    
    // Stats
    val stats = listOf(
        StatItem("Total Setoran", halaqoh?.stats?.totalSetoran?.toString() ?: "0", Icons.Outlined.Assignment),
        StatItem("Rata-rata Nilai", halaqoh?.stats?.averageScore?.toString() ?: "0", Icons.Outlined.Star),
        StatItem("Santri Aktif", halaqoh?.stats?.activeSantri?.toString() ?: "0", Icons.Outlined.People)
    )
    
    val members = halaqoh?.members?.map { 
        MemberItem(
            id = it.santriId,
            name = it.santri?.name ?: "Santri",
            phone = it.santri?.phone, // Added phone
            isActive = it.santri?.isOnline ?: false,
            averageScore = 0.0
        )
    } ?: emptyList()
    
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }
    var memberToDelete by remember { mutableStateOf<MemberItem?>(null) } // Track member to delete

    if (memberToDelete != null) {
        AlertDialog(
            onDismissRequest = { memberToDelete = null },
            title = { Text("Hapus Santri") },
            text = { Text("Apakah Anda yakin ingin menghapus santri ${memberToDelete?.name} dari halaqoh ini?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        memberToDelete?.let { member ->
                            viewModel.removeMember(member.id)
                        }
                        memberToDelete = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { memberToDelete = null }) {
                    Text("Batal")
                }
            }
        )
    }
    
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Hapus Halaqoh") },
            text = { Text("Apakah Anda yakin ingin menghapus halaqoh ini? Tindakan ini tidak dapat dibatalkan.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteHalaqoh {
                            showDeleteDialog = false
                            onNavigateBack()
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    if (showEditDialog) {
        EditHalaqohDialog(
            initialName = halaqohName,
            initialDescription = halaqoh?.description ?: "",
            initialSchedule = halaqoh?.schedule ?: "",
            onDismiss = { showEditDialog = false },
            onSubmit = { name, desc, sched, uri ->
                val file = if (uri != null) {
                    com.tajwidmonitor.utils.FileUtils.getFileFromUri(context, uri)
                } else null
                
                viewModel.updateHalaqoh(name, desc, sched, file)
                showEditDialog = false
            },
            isLoading = uiState.isLoading,
            error = uiState.error
        )
    }
    
    LaunchedEffect(uiState.message) {
        uiState.message?.let {
            android.widget.Toast.makeText(context, it, android.widget.Toast.LENGTH_SHORT).show()
            viewModel.clearMessage()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = halaqohName,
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
                actions = {
                    IconButton(onClick = { onNavigateToChat(halaqohId) }) {
                        Icon(Icons.Outlined.Chat, contentDescription = "Chat")
                    }
                    IconButton(onClick = { showMenu = !showMenu }) {
                        Icon(Icons.Outlined.Settings, contentDescription = "Settings")
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                         DropdownMenuItem(
                            text = { Text("Edit Halaqoh") },
                            onClick = { 
                                showMenu = false
                                showEditDialog = true 
                            },
                            leadingIcon = {
                                Icon(
                                    Icons.Outlined.Edit, 
                                    contentDescription = null
                                )
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Hapus Halaqoh", color = MaterialTheme.colorScheme.error) },
                            onClick = { 
                                showMenu = false
                                showDeleteDialog = true 
                            },
                            leadingIcon = {
                                Icon(
                                    Icons.Outlined.Delete, 
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            TajwidFAB(
                onClick = { onNavigateToCreateTask(halaqohId) },
                icon = Icons.Default.Add,
                text = stringResource(R.string.halaqoh_start_session)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Access Code Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = CardShape,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = stringResource(R.string.halaqoh_code),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = halaqohCode,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 4.sp
                                ),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Row {
                            FilledIconButton(
                                onClick = { 
                                    val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                                    val clip = android.content.ClipData.newPlainText("Class Code", halaqohCode)
                                    clipboard.setPrimaryClip(clip)
                                    android.widget.Toast.makeText(context, "Code copied", android.widget.Toast.LENGTH_SHORT).show()
                                },
                                colors = IconButtonDefaults.filledIconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)
                                )
                            ) {
                                Icon(
                                    Icons.Outlined.ContentCopy,
                                    contentDescription = "Copy",
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            FilledIconButton(
                                onClick = { viewModel.refreshCode() },
                                colors = IconButtonDefaults.filledIconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f)
                                )
                            ) {
                                Icon(
                                    Icons.Outlined.Refresh,
                                    contentDescription = "Refresh",
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    }
                }
            }
            
            // Statistics
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(stats) { stat ->
                        StatCardSmall(stat)
                    }
                }
            }
            
            // Member List Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.halaqoh_santri_list),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = "${members.size} Santri",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            // Member List
            items(members) { member ->
                MemberCard(
                    member = member,
                    onRemove = { memberToDelete = member },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
        }
    }
}

data class StatItem(
    val label: String,
    val value: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

data class MemberItem(
    val id: Long,
    val name: String,
    val phone: String?, // Added phone
    val isActive: Boolean,
    val averageScore: Double
)

@Composable
private fun StatCardSmall(stat: StatItem) {
    Card(
        modifier = Modifier.width(120.dp),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = stat.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stat.value,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stat.label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MemberCard(
    member: MemberItem,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = member.name.take(1),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Info
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = member.name,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                    if (member.isActive) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                        )
                    }
                }
                Text(
                    text = "Rata-rata: ${member.averageScore.toInt()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            // Actions
            Row {
                // WhatsApp Button
                if (!member.phone.isNullOrEmpty()) {
                    IconButton(
                        onClick = { 
                            com.tajwidmonitor.utils.IntentUtils.openWhatsApp(context, member.phone)
                        }
                    ) {
                        // Using a standard icon for now, ideally use a specific WA icon asset
                        Icon(
                            imageVector = Icons.Outlined.Chat,
                            contentDescription = "WhatsApp",
                            tint = androidx.compose.ui.graphics.Color(0xFF25D366) // WhatsApp Green
                        )
                    }
                }
                
                // Remove button
                IconButton(onClick = onRemove) {
                    Icon(
                        imageVector = Icons.Outlined.RemoveCircleOutline,
                        contentDescription = "Remove",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditHalaqohDialog(
    initialName: String,
    initialDescription: String,
    initialSchedule: String,
    onDismiss: () -> Unit,
    onSubmit: (String, String, String, android.net.Uri?) -> Unit,
    isLoading: Boolean,
    error: String? = null
) {
    var name by remember { mutableStateOf(initialName) }
    var description by remember { mutableStateOf(initialDescription) }
    
    // Schedule parsing
    val initialSchedules = remember(initialSchedule) {
        if (initialSchedule.isBlank()) {
            listOf(Pair("Senin", "16:00"))
        } else {
            initialSchedule.split(";").map { part ->
                val subParts = part.trim().split(",")
                val day = subParts.getOrNull(0)?.trim() ?: "Senin"
                val time = subParts.getOrNull(1)?.trim() ?: "16:00"
                Pair(day, time)
            }
        }
    }
    
    // Schedules State
    val days = listOf("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Ahad")
    var schedules by remember { mutableStateOf(initialSchedules) }
    
    var showTimePickerForIndex by remember { mutableStateOf<Int?>(null) }
    val timeState = rememberTimePickerState(initialHour = 16, initialMinute = 0)
    
    // Image Picker
    var selectedImageUri by remember { mutableStateOf<android.net.Uri?>(null) }
    val launcher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia()
    ) { uri: android.net.Uri? ->
        selectedImageUri = uri
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Halaqoh") },
        text = {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.heightIn(max = 450.dp) // Slightly increased height for multiple schedules
            ) {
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
                                    Icon(Icons.Filled.ArrowDropDown, "Select Day")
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
                                    Icon(Icons.Filled.AccessTime, "Select Time")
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
                    
                    Spacer(modifier = Modifier.height(16.dp))

                    // Background Image Picker
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                         Text(
                            text = "Background Image",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp) // Slightly reduced to keep dialog compact
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .clickable { 
                                    launcher.launch(
                                        androidx.activity.result.PickVisualMediaRequest(
                                            androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.ImageOnly
                                        )
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (selectedImageUri != null) {
                                coil.compose.AsyncImage(
                                    model = selectedImageUri,
                                    contentDescription = "Selected Cover",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                )
                            } else {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = Icons.Outlined.Image,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "Tap to change image",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { 
                    val scheduleString = schedules.joinToString("; ") { "${it.first}, ${it.second}" }
                    onSubmit(name, description, scheduleString, selectedImageUri) 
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
                    Text("Simpan")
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
