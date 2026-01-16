package com.tajwidmonitor.ui.guru

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape
import java.text.SimpleDateFormat
import java.util.*

/**
 * Create Task Screen for Guru
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTaskScreen(
    onNavigateBack: () -> Unit,
    onTaskCreated: () -> Unit,
    viewModel: CreateTaskViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    
    // If halaqohId was passed via Nav, use it.
    // In a real app we might fetch the halaqoh name to display, 
    // but for now we'll assume the user came from a specific halaqoh context
    val preSelectedHalaqohId = viewModel.halaqohId
    
    var selectedSurah by remember { mutableStateOf("") }
    var ayatStart by remember { mutableStateOf("") }
    var ayatEnd by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    
    // Deadline State
    var selectedDate by remember { mutableStateOf<Long?>(null) }
    var selectedTimeHour by remember { mutableStateOf<Int?>(null) }
    var selectedTimeMinute by remember { mutableStateOf<Int?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    
    // Formatting deadline for display
    val dateDisplay = remember(selectedDate) {
        if (selectedDate != null) {
            val formatter = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
            formatter.format(Date(selectedDate!!))
        } else ""
    }
    
    val timeDisplay = remember(selectedTimeHour, selectedTimeMinute) {
        if (selectedTimeHour != null && selectedTimeMinute != null) {
            String.format("%02d:%02d", selectedTimeHour, selectedTimeMinute)
        } else ""
    }
    
    // Dropdown states
    var surahExpanded by remember { mutableStateOf(false) }
    val surahOptions = listOf("Al-Fatihah", "Al-Baqarah", "Ali 'Imran", "An-Nisa", "Al-Ma'idah")
    
    // Handle effects
    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            Toast.makeText(context, "Tugas berhasil dibuat", Toast.LENGTH_SHORT).show()
            viewModel.resetSuccess()
            onTaskCreated()
        }
    }
    
    LaunchedEffect(uiState.error) {
        if (uiState.error != null) {
            Toast.makeText(context, uiState.error, Toast.LENGTH_SHORT).show()
            viewModel.clearError()
        }
    }
    
    // Date Picker Dialog
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
             initialSelectedDateMillis = System.currentTimeMillis()
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedDate = datePickerState.selectedDateMillis
                    showDatePicker = false
                    // Open time picker after date
                    showTimePicker = true
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
    
    // Time Picker Dialog
    if (showTimePicker) {
        val timeState = rememberTimePickerState(initialHour = 23, initialMinute = 59)
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedTimeHour = timeState.hour
                    selectedTimeMinute = timeState.minute
                    showTimePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Batal")
                }
            },
            text = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    TimePicker(state = timeState)
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.task_create_title),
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
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                
                // Material Section
                Text(
                    text = stringResource(R.string.task_material),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Surah Dropdown
                ExposedDropdownMenuBox(
                    expanded = surahExpanded,
                    onExpandedChange = { surahExpanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedSurah,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(stringResource(R.string.task_select_surah)) },
                        leadingIcon = {
                            Icon(Icons.Outlined.MenuBook, contentDescription = null)
                        },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = surahExpanded)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = CardShape
                    )
                    ExposedDropdownMenu(
                        expanded = surahExpanded,
                        onDismissRequest = { surahExpanded = false }
                    ) {
                        surahOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    selectedSurah = option
                                    surahExpanded = false
                                }
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Ayat Range
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = ayatStart,
                        onValueChange = { ayatStart = it.filter { c -> c.isDigit() } },
                        label = { Text(stringResource(R.string.task_from_ayat)) },
                        leadingIcon = {
                            Icon(Icons.Outlined.FormatListNumbered, contentDescription = null)
                        },
                        modifier = Modifier.weight(1f),
                        shape = CardShape,
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = ayatEnd,
                        onValueChange = { ayatEnd = it.filter { c -> c.isDigit() } },
                        label = { Text(stringResource(R.string.task_to_ayat)) },
                        modifier = Modifier.weight(1f),
                        shape = CardShape,
                        singleLine = true
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Deadline Section
                Text(
                    text = stringResource(R.string.task_deadline),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                val deadlineText = if (selectedDate != null && selectedTimeHour != null) {
                    "$dateDisplay $timeDisplay"
                } else ""
                
                OutlinedTextField(
                    value = deadlineText,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(stringResource(R.string.task_deadline_label)) },
                    leadingIcon = {
                        Icon(Icons.Outlined.Event, contentDescription = null)
                    },
                    trailingIcon = {
                        IconButton(onClick = { showDatePicker = true }) {
                            Icon(Icons.Outlined.CalendarMonth, contentDescription = "Pick date")
                        }
                    },
                    placeholder = { Text("DD/MM/YYYY HH:mm") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showDatePicker = true },
                    enabled = false, // Use Clickable box
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledTextColor = MaterialTheme.colorScheme.onSurface,
                        disabledBorderColor = MaterialTheme.colorScheme.outline,
                        disabledLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        disabledTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = CardShape,
                    singleLine = true
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Notes
                TajwidTextArea(
                    value = notes,
                    onValueChange = { notes = it },
                    label = "${stringResource(R.string.task_notes)} (${stringResource(R.string.optional)})",
                    placeholder = "Catatan tambahan untuk santri...",
                    minLines = 3
                )
                
                Spacer(modifier = Modifier.height(24.dp))
            }
            
            // Submit Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                TajwidPrimaryButton(
                    text = stringResource(R.string.task_submit),
                    onClick = {
                         if (selectedDate != null && selectedTimeHour != null && preSelectedHalaqohId != null) {
                             // Format deadline to MySQL format: YYYY-MM-DD HH:mm:ss
                             val dbFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)
                             val calendar = Calendar.getInstance().apply {
                                 timeInMillis = selectedDate!!
                                 set(Calendar.HOUR_OF_DAY, selectedTimeHour!!)
                                 set(Calendar.MINUTE, selectedTimeMinute!!)
                                 set(Calendar.SECOND, 0)
                             }
                             val formattedDeadline = dbFormat.format(calendar.time)
                             
                             viewModel.createTask(
                                 halaqohId = preSelectedHalaqohId,
                                 title = "Setoran $selectedSurah $ayatStart-$ayatEnd",
                                 surahName = selectedSurah,
                                 ayatStart = ayatStart,
                                 ayatEnd = ayatEnd,
                                 deadline = formattedDeadline,
                                 notes = notes
                             )
                         }
                    },
                    loading = uiState.isLoading,
                    enabled = selectedSurah.isNotBlank() && 
                              ayatStart.isNotBlank() && 
                              ayatEnd.isNotBlank() &&
                              selectedDate != null &&
                              selectedTimeHour != null &&
                              !uiState.isLoading,
                    icon = Icons.Outlined.Send
                )
            }
        }
    }
}

