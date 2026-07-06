package com.example.taskflow.task.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.example.taskflow.task.tasks.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileHubScreen(
    currentUsername: String,
    viewModel: TaskViewModel,
    onUsernameUpdated: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var textState by remember { mutableStateOf(currentUsername) }
    val liveTasks by viewModel.tasks.collectAsState()

    // 📊 ✅ FIXED: Dynamic Insight Queries mapped to the item '.status' property
    val activeTasksCount = liveTasks.count { it.status != "Completed" }
    val completedTasksCount = liveTasks.count { it.status == "Completed" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile Hub") },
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
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = textState,
                onValueChange = { textState = it }, // Let user edit freely before saving
                label = { Text("Edit Username") },
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text(
                text = "Live Activity Insights",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Card(modifier = Modifier.weight(1f).padding(4.dp)) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Active Trackers", style = MaterialTheme.typography.bodySmall)
                        Text("$activeTasksCount", style = MaterialTheme.typography.headlineMedium)
                    }
                }
                Card(modifier = Modifier.weight(1f).padding(4.dp)) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Completed", style = MaterialTheme.typography.bodySmall)
                        Text("$completedTasksCount", style = MaterialTheme.typography.headlineMedium)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f)) // Pushes the button to the bottom of the screen

            // 💾 🌟 New Save Profile Button Layout
            Button(
                onClick = {
                    if (textState.isBlank()) {
                        Toast.makeText(context, "Username cannot be blank!", Toast.LENGTH_SHORT).show()
                    } else {
                        onUsernameUpdated(textState) // Safely commits state to AppNavigation storage
                        Toast.makeText(context, "Profile updated successfully!", Toast.LENGTH_SHORT).show()
                        onNavigateBack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Save Profile", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}
