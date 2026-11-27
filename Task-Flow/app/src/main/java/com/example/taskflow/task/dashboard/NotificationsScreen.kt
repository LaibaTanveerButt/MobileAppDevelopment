package com.example.taskflow.task.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskflow.task.tasks.TaskItem
import com.example.taskflow.task.tasks.TaskViewModel
import com.example.taskflow.ui.theme.* // 🌟 Dynamically imports your high-fidelity Dribbble typography colors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    viewModel: TaskViewModel,
    onNavigateBack: () -> Unit
) {
    val liveTasks by viewModel.tasks.collectAsState()

    // 🔍 Filter items into discrete status categories matching your wireframe metrics
    val pendingTasks = liveTasks.filter { it.status == "Pending" || it.status.isEmpty() }
    val delayedTasks = liveTasks.filter { it.status == "Delayed" }
    val completedTasks = liveTasks.filter { it.status == "Completed" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Alert Center",
                        style = MaterialTheme.typography.titleMedium,
                        color = HighVisibilityLabel, // ✅ FIXED: Clear silver-white title text override
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = CrispWhiteText // ✅ FIXED: High contrast hardware navigation arrow
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepVelvetBackdrop // Clean obsidian blend line
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp) // Tightened spacing layout density
        ) {
            item {
                Text(
                    text = "System Alerts",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = CrispWhiteText, // ✅ FIXED: Replaced old hardcoded dark blue
                    modifier = Modifier.padding(vertical = 12.dp)
                )
            }

            // ⏳ Section 1: Pending Tasks & Deadlines
            item {
                NotificationSectionHeader(title = "Pending Tracks", titleColor = RoyalIndigoPrimary) // Vivid Dribbble Indigo
            }
            if (pendingTasks.isEmpty()) {
                item { Text("No current pending assignments.", fontSize = 14.sp, color = SoftMutedGrayText) }
            } else {
                items(pendingTasks) { task ->
                    NotificationTaskRow(task = task, showDeadline = true)
                }
            }

            // ⚠️ Section 2: Delayed Tasks
            item {
                NotificationSectionHeader(title = "Delayed Milestones", titleColor = CoralOrangeSecondary) // Vivid Coral Red
            }
            if (delayedTasks.isEmpty()) {
                item { Text("Zero delayed operations tracked.", fontSize = 14.sp, color = SoftMutedGrayText) }
            } else {
                items(delayedTasks) { task ->
                    NotificationTaskRow(task = task, showDeadline = false)
                }
            }

            // ✅ Section 3: Completed Tasks
            item {
                NotificationSectionHeader(title = "Completed Activity", titleColor = ElectricTealAccent) // Luminous Emerald Green
            }
            if (completedTasks.isEmpty()) {
                item { Text("No tasks marked complete yet.", fontSize = 14.sp, color = SoftMutedGrayText) }
            } else {
                items(completedTasks) { task ->
                    NotificationTaskRow(task = task, showDeadline = false)
                }
            }
        }
    }
}

@Composable
fun NotificationSectionHeader(title: String, titleColor: androidx.compose.ui.graphics.Color) {
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = titleColor,
        modifier = Modifier.padding(bottom = 4.dp)
    )
}

@Composable
fun NotificationTaskRow(task: TaskItem, showDeadline: Boolean) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = GlassySurfaceCard // ✅ ADDED: Wraps items in standard high-contrast dark card containers
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "•  ${task.title}",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = CrispWhiteText, // ✅ FIXED: High-visibility sharp white text layout
                modifier = Modifier.weight(1f)
            )
            if (showDeadline) {
                Text(
                    text = task.deadline,
                    fontSize = 13.sp,
                    color = HighVisibilityLabel, // ✅ FIXED: Sharp, legible text labels
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
