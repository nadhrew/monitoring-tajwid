package com.tajwidmonitor.ui.santri

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape
import com.tajwidmonitor.ui.theme.GradeA
import com.tajwidmonitor.ui.theme.GradeB
import com.tajwidmonitor.ui.theme.GradeC

/**
 * Feedback Detail Screen for Santri
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackDetailScreen(
    submissionId: Long,
    onNavigateBack: () -> Unit,
    onRetryTask: (Long) -> Unit,
    viewModel: FeedbackViewModel = hiltViewModel()
) {
    LaunchedEffect(submissionId) {
        viewModel.getFeedback(submissionId)
    }

    val uiState by viewModel.uiState.collectAsState()
    
    var isPlaying by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.feedback_title),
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
            when (val state = uiState) {
                is FeedbackUiState.Loading -> {
                     CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is FeedbackUiState.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is FeedbackUiState.Success -> {
                    val submission = state.submission
                    val grade = submission.grade
                    val task = submission.task
                    
                    if (grade == null || task == null) {
                        Text("Data grading belum tersedia", modifier = Modifier.align(Alignment.Center))
                        return@Box
                    }

                    val surahName = task.surahName ?: task.title
                    val ayatRange = if(task.ayatStart != null) "${task.ayatStart}-${task.ayatEnd}" else ""
                    val totalScore = grade.totalScore.toInt()
                    val gradeLetter = grade.gradeLetter
                    // Determine Color based on Grade Letter or Score
                    val gradeColor = when {
                        totalScore >= 90 -> GradeA
                        totalScore >= 80 -> GradeB
                        else -> GradeC
                    }

                    val scores = listOf(
                        ScoreBreakdown("Makharijul Huruf", grade.scoreMakhraj),
                        ScoreBreakdown("Sifatul Huruf", grade.scoreSifat),
                        ScoreBreakdown("Ahkamul Madd", grade.scoreMad),
                        ScoreBreakdown("Ahkamul Nun & Mim", grade.scoreNunMim),
                        ScoreBreakdown("Kelancaran", grade.scoreKelancaran)
                    )

                    val guruNotes = grade.notes ?: ""
                    // TODO: handle audio feedback URL playback
                    val hasAudioFeedback = !grade.audioFeedback.isNullOrEmpty()

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        // Score Header
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            shape = CardShape,
                            colors = CardDefaults.cardColors(
                                containerColor = gradeColor.copy(alpha = 0.1f)
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "$surahName: $ayatRange",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                )
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Text(
                                    text = totalScore.toString(),
                                    style = MaterialTheme.typography.displayLarge.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = gradeColor
                                )
                                
                                Text(
                                    text = gradeLetter,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = gradeColor
                                )
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                StatusChip(
                                    text = "Selesai",
                                    color = gradeColor
                                )
                            }
                        }
                        
                        // Score Breakdown
                        Text(
                            text = stringResource(R.string.feedback_score_breakdown),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            shape = CardShape,
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                scores.forEachIndexed { index, score ->
                                    ScoreRow(score)
                                    if (index < scores.size - 1) {
                                        HorizontalDivider(
                                            modifier = Modifier.padding(vertical = 12.dp),
                                            color = MaterialTheme.colorScheme.outlineVariant
                                        )
                                    }
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Audio Feedback
                        if (hasAudioFeedback) {
                            Text(
                                text = stringResource(R.string.feedback_guru_audio),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp),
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
                                        repeat(25) {
                                            val height = (8..32).random().dp
                                            Box(
                                                modifier = Modifier
                                                    .width(3.dp)
                                                    .height(height)
                                                    .clip(RoundedCornerShape(1.5.dp))
                                                    .background(
                                                        MaterialTheme.colorScheme.primary.copy(
                                                            alpha = if (it < 10) 1f else 0.4f
                                                        )
                                                    )
                                            )
                                        }
                                    }
                                    
                                    Spacer(modifier = Modifier.width(16.dp))
                                    
                                    Text(
                                        text = "Audio",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            
                            Spacer(modifier = Modifier.height(24.dp))
                        }
                        
                        // Guru Notes
                        if (guruNotes.isNotBlank()) {
                            Text(
                                text = stringResource(R.string.feedback_guru_notes),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp),
                                shape = CardShape,
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.FormatQuote,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = guruNotes,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(32.dp))
                        
                        // Retry Button (if score allows)
                        if (totalScore < 85) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)
                            ) {
                                TajwidSecondaryButton(
                                    text = stringResource(R.string.feedback_retry),
                                    onClick = { onRetryTask(submission.taskId) },
                                    icon = Icons.Outlined.Refresh
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        }
    }
}

data class ScoreBreakdown(
    val category: String,
    val score: Int
)

@Composable
private fun ScoreRow(score: ScoreBreakdown) {
    val scoreColor = when {
        score.score >= 90 -> GradeA
        score.score >= 80 -> GradeB
        else -> GradeC
    }
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = score.category,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            LinearProgressIndicator(
                progress = { score.score / 100f },
                modifier = Modifier
                    .width(80.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = scoreColor,
                trackColor = scoreColor.copy(alpha = 0.2f)
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Text(
                text = score.score.toString(),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = scoreColor,
                modifier = Modifier.width(32.dp),
                textAlign = TextAlign.End
            )
        }
    }
}
