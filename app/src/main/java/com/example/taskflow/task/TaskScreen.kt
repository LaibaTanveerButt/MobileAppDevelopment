package com.example.taskflow.ui.task

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskflow.ui.theme.FocusBluePrimary
import com.example.taskflow.ui.theme.FocusTextDark

@Composable
fun TaskScreen(
    userName: String, // 👈 Step 4 Modification: Accept dynamic profile user string
    viewModel: TaskViewModel
) {
    val taskList by viewModel.tasks.collectAsState()

    Scaffold(
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text(
                text = "WELCOME BACK",
                style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray, letterSpacing = 1.sp)
            )
            // 👈 Step 4 Modification: Injects the safe dynamic registration string!
            Text(
                text = "Hi, $userName 👋",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = FocusTextDark,
                    fontWeight = FontWeight.Bold
                )
            )

            // ... Rest of your existing TaskScreen layout stays exactly the same!


            Spacer(modifier = Modifier.height(24.dp))

            // 2. Exact "Create Task +" Pill Button from your mockup
            Button(
                onClick = {
                    // Temporary hardcoded add until we hook up the actual Create Task Screen layout
                    viewModel.addTask("New UI Task Assignment")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = FocusBluePrimary)
            ) {
                Text(
                    text = "Create Task  +",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // 3. Clean Task Feed
            LazyColumn(
                modifier = Modifier.fillMaxWidth(), // 👈 Fixed typo here
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(taskList) { task ->
                    TaskCard(
                        task = task,
                        onClick = { /* Will open detail pane later */ }
                    )
                }
            }
        }
    }
}
