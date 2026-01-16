package com.tajwidmonitor.ui.santri

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.data.model.calculateGradeLetter
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape

/**
 * Home Screen for Santri
 */
@Composable
fun HomeSantriScreen(
    onNavigateToTasks: () -> Unit,
    onNavigateToMaterials: () -> Unit,
    onNavigateToJoinHalaqoh: () -> Unit,
    onNavigateToHalaqohDetail: (Long) -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToDoTask: (Long) -> Unit,
    onNavigateToFeedback: (Long) -> Unit,
    viewModel: HomeSantriViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    // Refresh data when screen appears
    LaunchedEffect(Unit) {
        viewModel.refreshData()
    }
    
    val userName = uiState.user?.name ?: stringResource(R.string.santri_greeting)
    val halaqoh = uiState.halaqohs.firstOrNull()
    val hasHalaqoh = halaqoh != null
    val halaqohName = halaqoh?.name ?: ""
    
    // Calculate progress based on tasks
    val totalTasks = uiState.activeTasks.size + uiState.completedTasks.size
    val progress = if (totalTasks > 0) {
        uiState.completedTasks.size.toFloat() / totalTasks.toFloat()
    } else {
        0f
    }
    
    // Most urgent active task
    val urgentTask = uiState.activeTasks.minByOrNull { it.deadline }
    
    // Recent submissions with grades
    val recentSubmissions = uiState.completedTasks
        .filter { it.submission?.status == com.tajwidmonitor.data.model.SubmissionStatus.GRADED }
        .take(3)
    
    Scaffold(
        bottomBar = {
            SantriBottomNavigation(
                currentRoute = "home",
                onNavigateToHome = { },
                onNavigateToTasks = onNavigateToTasks,
                onNavigateToMaterials = onNavigateToMaterials,
                onNavigateToHalaqoh = { 
                    if (hasHalaqoh) {
                        onNavigateToHalaqohDetail(halaqoh!!.id)
                    } else {
                        onNavigateToJoinHalaqoh()
                    }
                },
                onNavigateToProfile = onNavigateToProfile
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Header
            item {
                SantriHomeHeader(
                    userName = userName,
                    onNotificationClick = { }
                )
            }
            
            // Halaqoh Info or Join Prompt
            item {
                if (hasHalaqoh) {
                    HalaqohInfoCard(
                        halaqohName = halaqohName,
                        progress = progress,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                } else {
                    JoinHalaqohPrompt(
                        onClick = onNavigateToJoinHalaqoh,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
            
            // Active Task Card
            if (urgentTask != null) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.santri_active_task),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    ActiveTaskCard(
                        surahName = urgentTask.surahName ?: urgentTask.title,
                        ayatRange = if (urgentTask.ayatStart != null) "${urgentTask.ayatStart}-${urgentTask.ayatEnd}" else "",
                        deadline = urgentTask.deadline,
                        isUrgent = true, // Logic could be improved based on date comparison
                        onDoTask = { onNavigateToDoTask(urgentTask.id) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
            
            // Recent Scores
            if (recentSubmissions.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.santri_recent_scores),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = stringResource(R.string.see_all),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.clickable { onNavigateToTasks() }
                        )
                    }
                }
                
                // Score items
                items(recentSubmissions) { task ->
                    val grade = task.submission?.grade
                    if (grade != null) {
                        ScoreCard(
                            surahName = task.surahName ?: task.title,
                            score = grade.totalScore.toInt(),
                            gradeLetter = grade.gradeLetter,
                            gradeColor = MaterialTheme.colorScheme.primary,
                            onClick = { onNavigateToFeedback(task.submission.id) },
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SantriHomeHeader(
    userName: String,
    onNotificationClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userName.take(1).uppercase(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column {
                Text(
                    text = stringResource(R.string.santri_greeting),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
                Text(
                    text = userName,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
        
        IconButton(onClick = onNotificationClick) {
            Icon(
                imageVector = Icons.Default.NotificationsNone,
                contentDescription = "Notifications"
            )
        }
    }
}

@Composable
private fun HalaqohInfoCard(
    halaqohName: String,
    progress: Float,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.santri_current_halaqoh),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                    )
                    Text(
                        text = halaqohName,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
                Icon(
                    imageVector = Icons.Outlined.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f),
                    modifier = Modifier.size(40.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Progress Hafalan",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = MaterialTheme.colorScheme.onPrimary,
                trackColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.3f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${(progress * 100).toInt()}% Selesai",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
private fun JoinHalaqohPrompt(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.GroupAdd,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.join_halaqoh_empty),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Gabung dengan kode dari guru",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun ActiveTaskCard(
    surahName: String,
    ayatRange: String,
    deadline: String,
    isUrgent: Boolean,
    onDoTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusChip(
                    text = "Hafalan",
                    color = MaterialTheme.colorScheme.primary
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (isUrgent) {
                        Icon(
                            imageVector = Icons.Outlined.Warning,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                    }
                    Text(
                        text = deadline,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isUrgent) MaterialTheme.colorScheme.error 
                                else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "$surahName: $ayatRange",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            TajwidSmallButton(
                text = stringResource(R.string.santri_do_task),
                onClick = onDoTask,
                isPrimary = true,
                icon = Icons.Outlined.Mic,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun ScoreCard(
    surahName: String,
    score: Int,
    gradeLetter: String,
    gradeColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(gradeColor.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = gradeColor
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = surahName,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                    Text(
                        text = gradeLetter,
                        style = MaterialTheme.typography.bodySmall,
                        color = gradeColor
                    )
                }
            }
            
            Text(
                text = score.toString(),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = gradeColor
            )
        }
    }
}

@Composable
fun SantriBottomNavigation(
    currentRoute: String,
    onNavigateToHome: () -> Unit,
    onNavigateToTasks: () -> Unit,
    onNavigateToMaterials: () -> Unit,
    onNavigateToHalaqoh: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp
    ) {
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = onNavigateToHome,
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Home,
                    contentDescription = stringResource(R.string.nav_home)
                )
            },
            label = { Text(stringResource(R.string.nav_home)) }
        )
        NavigationBarItem(
            selected = currentRoute == "materials",
            onClick = onNavigateToMaterials,
            icon = {
                Icon(
                    imageVector = Icons.Outlined.MenuBook,
                    contentDescription = "Materi" // TODO: Add string resource
                )
            },
            label = { Text("Materi") } // TODO: Add string resource
        )
        NavigationBarItem(
            selected = currentRoute == "tasks",
            onClick = onNavigateToTasks,
            icon = { Icon(Icons.Outlined.Assignment, contentDescription = stringResource(R.string.nav_tasks)) },
            label = { Text(stringResource(R.string.nav_tasks)) }
        )
        NavigationBarItem(
            selected = currentRoute == "halaqoh",
            onClick = onNavigateToHalaqoh,
            icon = { Icon(Icons.Outlined.Mosque, contentDescription = "Halaqoh") },
            label = { Text("Halaqoh") }
        )
        NavigationBarItem(
            selected = currentRoute == "profile",
            onClick = onNavigateToProfile,
            icon = { Icon(Icons.Outlined.Person, contentDescription = stringResource(R.string.nav_profile)) },
            label = { Text(stringResource(R.string.nav_profile)) }
        )
    }
}
