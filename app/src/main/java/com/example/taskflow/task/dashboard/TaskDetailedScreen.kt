package com.example.taskflow.task.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit // ✅ FIXED: Added missing icon import
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskflow.task.tasks.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailsScreen(
    taskId: String,
    viewModel: TaskViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToEditTask: (String) -> Unit // ✅ FIXED: Parameter declaration added
) {
    val liveTasks by viewModel.tasks.collectAsState()

    val currentTask = remember(liveTasks, taskId) {
        liveTasks.find { it.id == taskId }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Task Inspector") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    // ✅ FIXED: Connected to edit redirect handler cleanly
                    IconButton(onClick = { onNavigateToEditTask(taskId) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit Task Parameters")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (currentTask != null) {
                Text(text = "Title: ${currentTask.title}", style = MaterialTheme.typography.titleLarge)
                Text(text = "Category: ${currentTask.category}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Priority: ${currentTask.priority}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Deadline: ${currentTask.deadline}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Current Status: ${currentTask.status}", style = MaterialTheme.typography.bodyLarge)
            } else {
                Text(text = "No parameters found for task profile index $taskId")
            }
        }
    }
}
