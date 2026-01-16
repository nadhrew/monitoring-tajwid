package com.tajwidmonitor.ui.guru

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tajwidmonitor.R
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape

/**
 * Grading Screen for Guru
 * Based on: stitch_login_screen (11)/code.html
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradingScreen(
    submissionId: Long,
    onNavigateBack: () -> Unit,
    onGradeSubmitted: () -> Unit,
    viewModel: GradingViewModel = androidx.hilt.navigation.compose.hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(submissionId) {
        viewModel.loadSubmission(submissionId)
    }
    
    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onGradeSubmitted()
        }
    }

    // Dynamic data from state
    val submission = uiState.submission
    val studentName = submission?.santri?.name ?: "-"
    val material = submission?.task?.title ?: "-"
    // Simple date formatting if string is ISO, or just show as is for now
    val submittedAt = submission?.submittedAt ?: "-"
    val audioDuration = submission?.audioDuration?.let { 
        val min = it / 60
        val sec = it % 60
        "%02d:%02d".format(min, sec)
    } ?: "00:00"
    
    // Grading state
    var scoreMakhraj by remember { mutableStateOf("") }
    var scoreSifat by remember { mutableStateOf("") }
    var scoreMad by remember { mutableStateOf("") }
    var scoreNunMim by remember { mutableStateOf("") }
    var scoreKelancaran by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var isRecording by remember { mutableStateOf(false) }
    var hasRecording by remember { mutableStateOf(false) }
    var isPlaying by remember { mutableStateOf(false) }
    
    if (uiState.isLoading && submission == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.grading_title),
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
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                
                // Student Info Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = CardShape,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            if (submission?.santri?.profilePhoto != null) {
                                coil.compose.AsyncImage(
                                    model = submission.santri.profilePhoto,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                )
                            } else {
                                Text(
                                    text = studentName.take(1),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = studentName,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = material,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = submittedAt,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Audio Player Section
                Text(
                    text = stringResource(R.string.grading_audio_title),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = CardShape,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledIconButton(
                            onClick = { isPlaying = !isPlaying },
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                contentDescription = if (isPlaying) "Stop" else "Play"
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        // Waveform placeholder
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            repeat(20) {
                                val height = (8..32).random().dp
                                Box(
                                    modifier = Modifier
                                        .width(4.dp)
                                        .height(height)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(
                                            MaterialTheme.colorScheme.primary.copy(
                                                alpha = if (it < 8) 1f else 0.4f
                                            )
                                        )
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Text(
                            text = audioDuration,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Grading Section
                Text(
                    text = stringResource(R.string.grading_section_title),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = stringResource(R.string.grading_section_subtitle),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Score inputs
                GradeInput(
                    label = stringResource(R.string.grading_makhraj),
                    value = scoreMakhraj,
                    onValueChange = { scoreMakhraj = it.take(3).filter { c -> c.isDigit() } }
                )
                GradeInput(
                    label = stringResource(R.string.grading_sifat),
                    value = scoreSifat,
                    onValueChange = { scoreSifat = it.take(3).filter { c -> c.isDigit() } }
                )
                GradeInput(
                    label = stringResource(R.string.grading_mad),
                    value = scoreMad,
                    onValueChange = { scoreMad = it.take(3).filter { c -> c.isDigit() } }
                )
                GradeInput(
                    label = stringResource(R.string.grading_nun_mim),
                    value = scoreNunMim,
                    onValueChange = { scoreNunMim = it.take(3).filter { c -> c.isDigit() } }
                )
                GradeInput(
                    label = stringResource(R.string.grading_kelancaran),
                    value = scoreKelancaran,
                    onValueChange = { scoreKelancaran = it.take(3).filter { c -> c.isDigit() } }
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Voice Correction Recording
                Text(
                    text = stringResource(R.string.grading_record_correction),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = CardShape,
                    colors = CardDefaults.cardColors(
                        containerColor = if (isRecording) 
                            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
                            else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        FilledIconButton(
                            onClick = { 
                                isRecording = !isRecording
                                if (!isRecording) hasRecording = true
                            },
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = if (isRecording) 
                                    MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.size(56.dp)
                        ) {
                            Icon(
                                imageVector = if (isRecording) Icons.Default.Stop else Icons.Outlined.Mic,
                                contentDescription = if (isRecording) "Stop" else "Record",
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Column {
                            Text(
                                text = if (isRecording) "Merekam..." 
                                       else if (hasRecording) "Rekaman tersimpan"
                                       else stringResource(R.string.grading_tap_to_record),
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Medium
                                )
                            )
                            Text(
                                text = stringResource(R.string.grading_max_duration),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Notes
                TajwidTextArea(
                    value = notes,
                    onValueChange = { notes = it },
                    label = "${stringResource(R.string.grading_notes)} (${stringResource(R.string.optional)})",
                    placeholder = "Catatan untuk santri...",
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
                    text = stringResource(R.string.grading_submit),
                    onClick = {
                        viewModel.submitGrade(
                            submissionId = submissionId,
                            makhraj = scoreMakhraj,
                            sifat = scoreSifat,
                            mad = scoreMad,
                            nunMim = scoreNunMim,
                            kelancaran = scoreKelancaran,
                            notes = notes
                        )
                    },
                    loading = uiState.isLoading,
                    enabled = scoreMakhraj.isNotBlank() && 
                              scoreSifat.isNotBlank() && 
                              scoreMad.isNotBlank() &&
                              scoreNunMim.isNotBlank() &&
                              scoreKelancaran.isNotBlank(),
                    icon = Icons.Outlined.Check
                )
            }
        }
    }
}

@Composable
private fun GradeInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.width(80.dp),
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            placeholder = { Text("0-100") },
            shape = RoundedCornerShape(12.dp)
        )
    }
}
