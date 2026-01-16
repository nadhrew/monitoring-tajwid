package com.tajwidmonitor.ui.santri

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.data.model.Task
import com.tajwidmonitor.ui.components.*
import com.tajwidmonitor.ui.theme.CardShape
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

import androidx.compose.ui.input.nestedscroll.nestedScroll

/**
 * Task List Screen for Santri
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDoTask: (Long) -> Unit,
    onNavigateToFeedback: (Long) -> Unit,
    viewModel: TaskViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf(
        stringResource(R.string.task_tab_active),
        stringResource(R.string.task_tab_done),
        stringResource(R.string.task_tab_all)
    )

    val lifecycleOwner = androidx.compose.ui.platform.LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                viewModel.fetchStudentTasks()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val uiState by viewModel.uiState.collectAsState()
    
    // Pull to Refresh State
    val pullRefreshState = androidx.compose.material3.pulltorefresh.rememberPullToRefreshState()
    val isLoading = uiState is TaskUiState.Loading
    
    if (pullRefreshState.isRefreshing) {
        LaunchedEffect(true) {
            viewModel.fetchStudentTasks()
        }
    }
    
    LaunchedEffect(isLoading) {
        if (!isLoading) {
            pullRefreshState.endRefresh()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.task_list_title),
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
            // Tabs
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                                )
                            )
                        }
                    )
                }
            }

            // Content
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .nestedScroll(pullRefreshState.nestedScrollConnection)
                    .clipToBounds()
            ) {
                when (val state = uiState) {
                    is TaskUiState.Loading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                    is TaskUiState.Error -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = state.message,
                                color = MaterialTheme.colorScheme.error
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { viewModel.fetchStudentTasks() }) {
                                Text("Retry")
                            }
                        }
                    }
                    is TaskUiState.Success -> {
                        val tasks = state.tasks
                        val activeTasks = tasks.filter { it.submission == null }
                        val completedTasks = tasks.filter { it.submission != null }

                        val currentList = when (selectedTab) {
                            0 -> activeTasks
                            1 -> completedTasks
                            else -> tasks
                        }

                        if (currentList.isEmpty()) {
                            EmptyState(
                                message = if(selectedTab == 0) "Tidak ada tugas aktif" else "Tidak ada tugas"
                            )
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // Active section
                                if (selectedTab == 0 || selectedTab == 2) {
                                    if (activeTasks.isNotEmpty()) {
                                        item {
                                            Text(
                                                text = stringResource(R.string.task_this_week),
                                                style = MaterialTheme.typography.titleSmall.copy(
                                                    fontWeight = FontWeight.Bold
                                                ),
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        items(activeTasks) { task ->
                                            TaskListItem(
                                                task = task,
                                                onDoTask = { onNavigateToDoTask(task.id) },
                                                onViewFeedback = { onNavigateToFeedback(task.id) }
                                            )
                                        }
                                    }
                                }

                                // Completed section
                                if (selectedTab == 1 || selectedTab == 2) {
                                    if (completedTasks.isNotEmpty()) {
                                        item {
                                            if (selectedTab == 2 && activeTasks.isNotEmpty()) Spacer(modifier = Modifier.height(8.dp))
                                            Text(
                                                text = stringResource(R.string.task_recently_done),
                                                style = MaterialTheme.typography.titleSmall.copy(
                                                    fontWeight = FontWeight.Bold
                                                ),
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        items(completedTasks) { task ->
                                            TaskListItem(
                                                task = task,
                                                onDoTask = { onNavigateToDoTask(task.id) },
                                                onViewFeedback = { onNavigateToFeedback(task.id) }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                
                // Pull to Refresh Indicator
                androidx.compose.material3.pulltorefresh.PullToRefreshContainer(
                    state = pullRefreshState,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }
        }
    }
}

@Composable
fun EmptyState(message: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Outlined.Assignment,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun TaskListItem(
    task: Task,
    onDoTask: () -> Unit,
    onViewFeedback: () -> Unit
) {
    val isCompleted = task.submission != null
    val grade = task.submission?.grade
    val daysLeft = getDaysLeft(task.deadline)
    val isUrgent = !isCompleted && daysLeft != null && daysLeft <= 1

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusChip(
                    text = task.taskType.name,
                    color = MaterialTheme.colorScheme.primary
                )

                if (isCompleted && grade != null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = grade.gradeLetter,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                } else if (isCompleted) {
                    // Submitted but not graded
                     Text(
                        text = "Menunggu Nilai",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (isUrgent) {
                            Icon(
                                imageVector = Icons.Outlined.Warning,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        
                        val deadlineText = if (daysLeft != null) {
                             if (daysLeft < 0) "Terlambat" else stringResource(R.string.task_days_left, daysLeft)
                        } else {
                             formatDate(task.deadline)
                        }
                        
                        Text(
                            text = deadlineText,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isUrgent || (daysLeft ?: 0) < 0) MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            val ayatText = if (task.ayatStart != null && task.ayatEnd != null) {
                "${task.ayatStart}-${task.ayatEnd}"
            } else {
                "" 
            }
            
            Text(
                text = "${task.surahName ?: task.title}: $ayatText",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (isCompleted) {
                TajwidSmallButton(
                    text = stringResource(R.string.task_view_feedback),
                    onClick = onViewFeedback,
                    isPrimary = false,
                    icon = Icons.Outlined.Visibility,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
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
}

// Helpers
private fun getDaysLeft(deadline: String): Long? {
    try {
        val format = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        val date = format.parse(deadline) ?: return null
        val diff = date.time - System.currentTimeMillis()
        return TimeUnit.MILLISECONDS.toDays(diff)
    } catch (e: Exception) {
        return null
    }
}

private fun formatDate(dateString: String): String {
    try {
        val input = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        val date = input.parse(dateString) ?: return dateString
        val output = SimpleDateFormat("dd MMM, HH:mm", Locale("id", "ID"))
        return output.format(date)
    } catch (e: Exception) {
        return dateString
    }
}
