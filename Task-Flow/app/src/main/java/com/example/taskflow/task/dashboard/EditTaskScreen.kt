package com.example.taskflow.task.dashboard

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.taskflow.task.tasks.TaskViewModel
import com.example.taskflow.task.tasks.TaskItem
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskScreen(
    taskId: String,
    viewModel: TaskViewModel,
    onNavigateBack: () -> Unit
) {
    val liveTasks by viewModel.tasks.collectAsState()

    // Find the specific task to edit out of the live registry state
    val targetTask = remember(liveTasks, taskId) {
        liveTasks.find { it.id == taskId }
    }

    if (targetTask == null) {
        Scaffold { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                Text(text = "Task records not found.")
            }
        }
        return
    }

    // Form inputs pre-filled with existing task data configurations
    var title by remember { mutableStateOf(targetTask.title) }
    var categoryInput by remember { mutableStateOf(targetTask.category) }
    var priority by remember { mutableStateOf(targetTask.priority) }
    var status by remember { mutableStateOf(targetTask.status) }

    // 🏷️ Category Suggestion Layout States
    val dbCategories = viewModel.existingCategories
    val defaultCategories = listOf("Engineering", "Design", "Marketing", "Personal")
    val suggestionsList = remember(dbCategories) {
        (dbCategories + defaultCategories).distinct()
    }

    // 📅 Smart Date-Time Initialization Parsing ("YYYY-MM-DD at HH:MM AM/PM")
    val parsedParts = remember(targetTask.deadline) {
        targetTask.deadline.split(" at ")
    }
    var dateText by remember { mutableStateOf(parsedParts.getOrElse(0) { "Select Date" }) }
    var timeText by remember { mutableStateOf(parsedParts.getOrElse(1) { "Select Time" }) }

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    // Native Date Picker Dialog Launcher
    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            dateText = "$year-${month + 1}-$dayOfMonth"
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    // Native Time Picker Dialog Launcher
    val timePickerDialog = TimePickerDialog(
        context,
        { _, hourOfDay, minute ->
            val amPm = if (hourOfDay < 12) "AM" else "PM"
            val hour12 = if (hourOfDay % 12 == 0) 12 else hourOfDay % 12
            val minuteString = String.format("%02d", minute)

            timeText = "$hour12:$minuteString $amPm"
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        false
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Modify Assignment Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Task Title Input
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Task Title") },
                modifier = Modifier.fillMaxWidth()
            )

            // 📅 Interactive Clickable Date Selection Box
            OutlinedTextField(
                value = dateText,
                onValueChange = {},
                label = { Text("Task Due Date") },
                readOnly = true,
                enabled = false,
                trailingIcon = { Icon(imageVector = Icons.Default.DateRange, contentDescription = "Select Date") },
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    disabledBorderColor = MaterialTheme.colorScheme.outline,
                    disabledTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { datePickerDialog.show() }
            )

            // ⏰ Interactive Clickable Time Selection Box
            OutlinedTextField(
                value = timeText,
                onValueChange = {},
                label = { Text("Task Due Time") },
                readOnly = true,
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    disabledBorderColor = MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { timePickerDialog.show() }
            )

            // 🏷️ Dynamic Custom Category Choice Selection System
            Column {
                Text("Task Category", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = categoryInput,
                    onValueChange = { categoryInput = it },
                    label = { Text("Type custom category name...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Quick Suggestions:", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                ) {
                    suggestionsList.forEach { suggestedCat ->
                        FilterChip(
                            selected = categoryInput.trim().equals(suggestedCat, ignoreCase = true),
                            onClick = { categoryInput = suggestedCat },
                            label = { Text(suggestedCat) }
                        )
                    }
                }
            }

            // Priority Index Input
            OutlinedTextField(
                value = priority,
                onValueChange = { priority = it },
                label = { Text("Priority Index (High, Medium, Low)") },
                modifier = Modifier.fillMaxWidth()
            )

            // Status Index Input
            OutlinedTextField(
                value = status,
                onValueChange = { status = it },
                label = { Text("Status Index (Pending, Completed, Paused)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Save Updates Action Trigger Button
            // 💡 Find your Save Updates button onClick block and add the AlarmScheduler line:
            Button(
                onClick = {
                    val finalCategory = categoryInput.trim().ifBlank { "General" }

                    if (dateText == "Select Date" || timeText == "Select Time") {
                        Toast.makeText(context, "Please choose both a date and a time!", Toast.LENGTH_SHORT).show()
                    } else if (title.isNotBlank()) {
                        val combinedDeadlineText = "$dateText at $timeText"

                        // 🌟 Call the background alarm scheduler to re-schedule/override the alert timer!
                        AlarmScheduler.scheduleTaskAlarm(
                            context = context,
                            taskId = taskId, // Passes the existing task ID perfectly
                            title = title,
                            category = finalCategory,
                            deadlineText = combinedDeadlineText
                        )

                        // Your existing update code call:
                        val updatedRecord = TaskItem(
                            id = taskId,
                            title = title,
                            category = finalCategory,
                            priority = priority,
                            deadline = combinedDeadlineText,
                            status = status
                        )
                        viewModel.updateTask(updatedRecord)
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                enabled = title.isNotBlank()
            ) {
                Text("Save Updates")
            }
        }
    }
}
