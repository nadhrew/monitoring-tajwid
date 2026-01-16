package com.tajwidmonitor.ui.guru

import android.media.AudioAttributes
import android.media.MediaPlayer
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.data.model.Grade
import com.tajwidmonitor.data.model.Submission
import com.tajwidmonitor.data.model.SubmissionStatus
import com.tajwidmonitor.data.model.Task
import com.tajwidmonitor.data.model.calculateGradeLetter
import com.tajwidmonitor.data.model.getGradeTitle
import com.tajwidmonitor.ui.components.TajwidPrimaryButton
import com.tajwidmonitor.ui.theme.CardShape
import com.tajwidmonitor.utils.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmissionDetailScreen(
    submissionId: Long,
    onNavigateBack: () -> Unit,
    viewModel: SubmissionsViewModel = hiltViewModel()
) {
    LaunchedEffect(submissionId) {
        viewModel.getSubmission(submissionId)
    }

    val detailState by viewModel.detailState.collectAsState()
    val gradingState by viewModel.gradingState.collectAsState()
    
    // Grading Form State
    var makhraj by remember { mutableStateOf("") }
    var sifat by remember { mutableStateOf("") }
    var mad by remember { mutableStateOf("") }
    var gunnah by remember { mutableStateOf("") }
    var kelancaran by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    
    // Calculated
    val totalScore = remember(makhraj, sifat, mad, gunnah, kelancaran) {
        val s1 = makhraj.toIntOrNull() ?: 0
        val s2 = sifat.toIntOrNull() ?: 0
        val s3 = mad.toIntOrNull() ?: 0
        val s4 = gunnah.toIntOrNull() ?: 0
        val s5 = kelancaran.toIntOrNull() ?: 0
        (s1 + s2 + s3 + s4 + s5) / 5
    }
    
    val gradeLetter = remember(totalScore) {
        calculateGradeLetter(totalScore.toDouble())
    }
    
    // Player State
    var isPlaying by remember { mutableStateOf(false) }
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
            mediaPlayer.release()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Detail Setoran",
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
                is SubmissionDetailUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is SubmissionDetailUiState.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is SubmissionDetailUiState.Success -> {
                    val submission = state.submission
                    var audioUrl: String? = null
                    
                    // Construct Audio URL
                    // Note: Ideally this should come from submission, but let's assume structure
                    // Need a Base URL constant or helper
                    if (submission.audioFile.isNotEmpty()) {
                        // Assuming audioFile is relative path like "submissions/xyz.m4a"
                        // Backend serves at storage/submissions/xyz.m4a usually via public link
                        // Or via an API endpoint.
                        // Let's assume we can construct it or it's full URL.
                        // Since backend stores "submissions/xyz", and usually link is /storage/submissions/xyz
                        // Let's hardcode base URL for now or if submission.audioFile is full URL use it.
                        // NOTE: For now assuming backend returns relative path, we need to append to base URL
                        // But wait, TaskRepository sends Multipart, Backend stores it.
                        // The Submission model in android has 'audioFile' : String.
                        audioUrl = if (submission.audioFile.startsWith("http")) submission.audioFile
                                   else "${Constants.BASE_URL_STORAGE}/${submission.audioFile}"
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ) {
                        // Student Info
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = submission.santri?.name?.take(1) ?: "?",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = submission.santri?.name ?: "Unknown",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = submission.submittedAt,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Task Info
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = CardShape,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha=0.5f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Tugas: ${submission.task?.title}",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                if (submission.task?.surahName != null) {
                                    Text("Surah: ${submission.task?.surahName} (Ayat ${submission.task?.ayatStart}-${submission.task?.ayatEnd})")
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Audio Player
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = CardShape,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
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
                                        if (audioUrl == null) return@FilledIconButton
                                        
                                        if (isPlaying) {
                                            mediaPlayer.pause()
                                            isPlaying = false
                                        } else {
                                            try {
                                                mediaPlayer.reset()
                                                mediaPlayer.setDataSource(audioUrl)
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
                                    modifier = Modifier.size(64.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                        contentDescription = "Play",
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                                
                                Spacer(modifier = Modifier.width(16.dp))
                                
                                Column {
                                    Text(
                                        text = "Durasi: ${submission.audioDuration ?: 0} detik",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    if (isPlaying) {
                                        Text(
                                            text = "Playing...",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(32.dp))
                        
                        // Grading Form
                        if (submission.status == com.tajwidmonitor.data.model.SubmissionStatus.GRADED) {
                            // Show Grade Result
                            Text(
                                text = "Hasil Penilaian",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            val grade = submission.grade
                            GradeDisplayRow("Makhraj", grade?.scoreMakhraj.toString())
                            GradeDisplayRow("Sifat", grade?.scoreSifat.toString())
                            GradeDisplayRow("Mad", grade?.scoreMad.toString())
                            GradeDisplayRow("Gunnah", grade?.scoreGunnah.toString())
                            GradeDisplayRow("Kelancaran", grade?.scoreKelancaran.toString())
                            Divider(modifier = Modifier.padding(vertical = 16.dp))
                            GradeDisplayRow("Total Score", grade?.totalScore?.toInt().toString(), true)
                            GradeDisplayRow("Grade", grade?.gradeLetter ?: "-", true)
                            
                            if (grade?.notes != null) {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text("Catatan:", style = MaterialTheme.typography.labelLarge)
                                Text(grade.notes, style = MaterialTheme.typography.bodyMedium)
                            }
                            
                        } else {
                            // Show Grading Inputs
                            Text(
                                text = "Form Penilaian",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            ScoreInput("Makhraj (0-20)", makhraj) { makhraj = it }
                            ScoreInput("Sifat (0-20)", sifat) { sifat = it }
                            ScoreInput("Mad (0-20)", mad) { mad = it }
                            ScoreInput("Gunnah (0-20)", gunnah) { gunnah = it }
                            ScoreInput("Kelancaran (0-20)", kelancaran) { kelancaran = it }
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            OutlinedTextField(
                                value = notes,
                                onValueChange = { notes = it },
                                label = { Text("Catatan / Feedback") },
                                modifier = Modifier.fillMaxWidth().height(120.dp)
                            )
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            
                            // Summary Preview
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("Total Skor", style = MaterialTheme.typography.labelMedium)
                                        Text("$totalScore", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text("Grade", style = MaterialTheme.typography.labelMedium)
                                        Text(gradeLetter, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
                                        Text(getGradeTitle(gradeLetter), style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            
                            TajwidPrimaryButton(
                                text = "Kirim Penilaian",
                                onClick = {
                                    viewModel.gradeSubmission(
                                        submissionId,
                                        makhraj.toIntOrNull() ?: 0,
                                        sifat.toIntOrNull() ?: 0,
                                        mad.toIntOrNull() ?: 0,
                                        gunnah.toIntOrNull() ?: 0,
                                        kelancaran.toIntOrNull() ?: 0,
                                        totalScore,
                                        gradeLetter,
                                        notes
                                    )
                                },
                                loading = gradingState is GradingState.Loading,
                                enabled = totalScore > 0,
                                icon = Icons.Outlined.CheckCircle
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScoreInput(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = { 
            if (it.isEmpty() || (it.toIntOrNull() != null && it.length <= 3)) {
                onValueChange(it)
            }
        },
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        singleLine = true
    )
}

@Composable
fun GradeDisplayRow(label: String, value: String, isBold: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Text(
            value, 
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = if(isBold) FontWeight.Bold else FontWeight.Normal,
                color = if(isBold) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
        )
    }
}
