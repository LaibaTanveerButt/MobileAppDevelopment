package com.example.taskflow.task.tasks

import com.example.taskflow.task.dashboard.AlarmScheduler
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.*

import android.content.Context
import android.content.ContextWrapper
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

// Helper extension to safely extract the Activity from any Compose Context wrapper
fun Context.findActivity(): Activity? {
    var currentContext = this
    while (currentContext is ContextWrapper) {
        if (currentContext is Activity) return currentContext
        currentContext = currentContext.baseContext
    }
    return null
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(
    viewModel: TaskViewModel,
    onNavigateBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }

    // 🏷️ Dynamic Category Collection directly from your ViewModel's active list
    var categoryInput by remember { mutableStateOf("") }
    val dbCategories = viewModel.existingCategories

    // Fallback defaults so the screen is never completely empty
    val defaultCategories = listOf("Engineering", "Design", "Marketing", "Personal")

    // Merge list on the fly and cleanly wipe duplicate entries
    val suggestionsList = remember(dbCategories) {
        (dbCategories + defaultCategories).distinct()
    }

    var priority by remember { mutableStateOf("Medium") }

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    // 📅 Date and Time Trackers
    var dateText by remember { mutableStateOf("Select Date") }
    var timeText by remember { mutableStateOf("Select Time") }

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

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            Toast.makeText(
                context,
                "Notifications are required to receive task reminders!",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    LaunchedEffect(Unit) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Premium Task") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Task Title Field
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
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Select Date"
                    )
                },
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

            // 🏷️ Custom Category Selection System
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

                Text(
                    "Quick Suggestions:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outline
                )
                Spacer(modifier = Modifier.height(4.dp))

                // Horizontal scrolling chip row for better layout scaling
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
                } // 🌟 Safely closed your horizontal chip row loop here
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 💾 🌟 Added Save Button right where your code cut off
            // 💾 Save Task Button Layout
            Button(
                onClick = {
                    if (title.isBlank()) {
                        Toast.makeText(context, "Please enter a task title!", Toast.LENGTH_SHORT).show()
                    } else if (dateText == "Select Date" || timeText == "Select Time") {
                        Toast.makeText(context, "Please select both a date and time!", Toast.LENGTH_SHORT).show()
                    } else {
                        // 🌟 Combine date and time to perfectly match the ViewModel format: "yyyy-M-d at h:mm a"
                        val combinedDeadline = "$dateText at $timeText"

                        // 📥 Save task directly into SharedPreferences storage via ViewModel
                        viewModel.addTask(
                            title = title,
                            category = categoryInput.ifBlank { "General" },
                            priority = priority,
                            deadline = combinedDeadline
                        )

                        Toast.makeText(context, "Task created successfully!", Toast.LENGTH_SHORT).show()
                        onNavigateBack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Save Task", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}
