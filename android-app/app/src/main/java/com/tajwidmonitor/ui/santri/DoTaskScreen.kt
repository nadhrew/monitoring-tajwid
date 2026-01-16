package com.tajwidmonitor.ui.santri

import android.Manifest
import android.media.AudioAttributes
import android.media.MediaPlayer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape
import com.tajwidmonitor.util.AudioRecorder
import java.io.File

/**
 * Do Task Screen for Santri (Recording hafalan)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoTaskScreen(
    taskId: Long,
    onNavigateBack: () -> Unit,
    onSubmitSuccess: () -> Unit,
    viewModel: TaskViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val audioRecorder = remember { AudioRecorder(context) }
    var audioFile by remember { mutableStateOf<File?>(null) }
    
    // Permission state
    var hasPermission by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        hasPermission = isGranted
    }

    LaunchedEffect(Unit) {
        viewModel.getTask(taskId)
    }

    // Task Detail State
    val detailState by viewModel.taskDetailState.collectAsState()
    val submissionState by viewModel.submissionState.collectAsState()

    // Handle submission success
    // Handle submission state
    LaunchedEffect(submissionState) {
        when (val state = submissionState) {
            is SubmissionState.Success -> {
                android.widget.Toast.makeText(context, "Tugas berhasil dikirim!", android.widget.Toast.LENGTH_SHORT).show()
                viewModel.resetSubmissionState()
                onSubmitSuccess()
            }
            is SubmissionState.Error -> {
                android.widget.Toast.makeText(context, state.message, android.widget.Toast.LENGTH_LONG).show()
                viewModel.resetSubmissionState()
            }
            else -> {}
        }
    }

    // Recording States
    var isRecording by remember { mutableStateOf(false) }
    var recordingDuration by remember { mutableStateOf(0) }
    var isPlaying by remember { mutableStateOf(false) }
    
    // Timer Effect
    LaunchedEffect(isRecording) {
        if (isRecording) {
            val startTime = System.currentTimeMillis()
            while (isRecording) {
                recordingDuration = ((System.currentTimeMillis() - startTime) / 1000).toInt()
                kotlinx.coroutines.delay(100) 
            }
        }
    }
    
    // Player
    val mediaPlayer = remember { 
        MediaPlayer().apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
        }
    }
    
    DisposableEffect(Unit) {
        onDispose {
            audioRecorder.stopRecording()
            mediaPlayer.release()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.do_task_title),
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (val state = detailState) {
                is TaskDetailUiState.Loading -> {
                     CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is TaskDetailUiState.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is TaskDetailUiState.Success -> {
                    val task = state.task
                    
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp)
                        ) {
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            // Task Info Card
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = CardShape,
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column {
                                            Text(
                                                text = stringResource(R.string.do_task_surah),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                                            )
                                            Text(
                                                text = task.surahName ?: task.title,
                                                style = MaterialTheme.typography.headlineSmall.copy(
                                                    fontWeight = FontWeight.Bold
                                                ),
                                                color = MaterialTheme.colorScheme.onPrimary
                                            )
                                        }
                                        Column(horizontalAlignment = Alignment.End) {
                                            if (task.ayatStart != null) {
                                                Text(
                                                    text = stringResource(R.string.do_task_ayat),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                                                )
                                                Text(
                                                    text = "${task.ayatStart}-${task.ayatEnd ?: task.ayatStart}",
                                                    style = MaterialTheme.typography.titleMedium.copy(
                                                        fontWeight = FontWeight.SemiBold
                                                    ),
                                                    color = MaterialTheme.colorScheme.onPrimary
                                                )
                                            }
                                        }
                                    }
                                    
                                    Spacer(modifier = Modifier.height(16.dp))
                                    
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Outlined.Schedule,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f),
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "${stringResource(R.string.do_task_deadline_label)}: ${task.deadline}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onPrimary
                                        )
                                    }
                                }
                            }
                            
                            // Notes from Guru
                            if (!task.notes.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(16.dp))
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = CardShape,
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Info,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(
                                                text = "Catatan dari Guru",
                                                style = MaterialTheme.typography.labelMedium.copy(
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = task.notes,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                                            )
                                        }
                                    }
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(40.dp))
                            
                            // Recording Section
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Recording button
                                Box(
                                    modifier = Modifier
                                        .size(160.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isRecording) MaterialTheme.colorScheme.error.copy(alpha = 0.1f)
                                            else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(120.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (isRecording) MaterialTheme.colorScheme.error
                                                else MaterialTheme.colorScheme.primary
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        FilledIconButton(
                                            onClick = {
                                                if (isRecording) {
                                                    // Stop recording
                                                    isRecording = false
                                                    audioRecorder.stopRecording()
                                                    
                                                    // Debug: Check file size
                                                    if (audioFile != null && audioFile!!.exists()) {
                                                        val size = audioFile!!.length()
                                                        android.widget.Toast.makeText(context, "File saved: $size bytes", android.widget.Toast.LENGTH_SHORT).show()
                                                    }
                                                } else {
                                                    // Start recording
                                                    if (hasPermission) {
                                                        val file = File(context.cacheDir, "rec_${System.currentTimeMillis()}.m4a")
                                                        audioFile = file
                                                        audioRecorder.startRecording(file)
                                                        isRecording = true
                                                    } else {
                                                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                                    }
                                                }
                                            },
                                            modifier = Modifier.size(80.dp),
                                            colors = IconButtonDefaults.filledIconButtonColors(
                                                containerColor = if (isRecording) MaterialTheme.colorScheme.error
                                                                 else MaterialTheme.colorScheme.primary
                                            )
                                        ) {
                                            Icon(
                                                imageVector = if (isRecording) Icons.Default.Stop 
                                                              else Icons.Outlined.Mic,
                                                contentDescription = if (isRecording) "Stop" else "Record",
                                                tint = MaterialTheme.colorScheme.onPrimary,
                                                modifier = Modifier.size(40.dp)
                                            )
                                        }
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Text(
                                    text = if (isRecording) stringResource(R.string.do_task_recording)
                                           else if (audioFile != null) "Rekaman tersimpan"
                                           else "Ketuk untuk mulai merekam (Izin Diperlukan)",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isRecording) MaterialTheme.colorScheme.error
                                            else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                
                                if (isRecording || audioFile != null) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = formatTime(recordingDuration),
                                        style = MaterialTheme.typography.headlineMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = if (isRecording) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(32.dp))
                            
                            // Playback controls (if recording exists)
                            if (audioFile != null && !isRecording) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = CardShape,
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.surface
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceEvenly
                                    ) {
                                        // Delete
                                        TextButton(
                                            onClick = { 
                                                audioFile = null 
                                                recordingDuration = 0
                                            },
                                            colors = ButtonDefaults.textButtonColors(
                                                contentColor = MaterialTheme.colorScheme.error
                                            )
                                        ) {
                                            Icon(Icons.Outlined.Delete, contentDescription = null)
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(stringResource(R.string.do_task_delete))
                                        }
                                        
                                        // Play
                                        FilledIconButton(
                                            onClick = { 
                                                if (isPlaying) {
                                                    mediaPlayer.pause()
                                                    isPlaying = false
                                                } else {
                                                     try {
                                                        mediaPlayer.reset()
                                                        mediaPlayer.setDataSource(audioFile!!.absolutePath)
                                                        mediaPlayer.prepare()
                                                        mediaPlayer.start()
                                                        isPlaying = true
                                                        mediaPlayer.setOnCompletionListener {
                                                            isPlaying = false
                                                        }
                                                    } catch (e: Exception) {
                                                        e.printStackTrace()
                                                    }
                                                }
                                            },
                                            colors = IconButtonDefaults.filledIconButtonColors(
                                                containerColor = MaterialTheme.colorScheme.primary
                                            )
                                        ) {
                                            Icon(
                                                imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                                contentDescription = if (isPlaying) "Stop" else "Play"
                                            )
                                        }
                                        
                                        // Duration
                                        Text(
                                            text = formatTime(recordingDuration),
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        )
                                    }
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(24.dp))
                        }
                        
                        // Submit Button
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            TajwidPrimaryButton(
                                text = stringResource(R.string.do_task_submit),
                                onClick = {
                                    if (audioFile != null) {
                                        viewModel.submitTask(task.id, audioFile!!, recordingDuration, null)
                                    }
                                },
                                loading = submissionState is SubmissionState.Loading,
                                enabled = audioFile != null,
                                icon = Icons.Outlined.Send
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return String.format("%02d:%02d", mins, secs)
}
