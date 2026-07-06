package com.example.taskflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.taskflow.task.AppNavigation
import com.example.taskflow.task.tasks.TaskViewModel
import com.example.taskflow.ui.theme.TaskFlowTheme

class MainActivity : ComponentActivity() {

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskFlowTheme {
                // 💡 FIXED: Removed navController parameter since AppNavigation manages it internally
                AppNavigation(viewModel = taskViewModel)
            }
        }
    }
}
