package com.example.taskflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.taskflow.ui.AppNavigation // 👈 Safe Explicit Navigation Import
import com.example.taskflow.ui.task.TaskViewModel // 👈 Safe Explicit ViewModel Import
import com.example.taskflow.ui.theme.TaskFlowTheme

class MainActivity : ComponentActivity() {

    // 1. Declare and initialize the ViewModel instance at the class level
    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskFlowTheme {
                // 2. Safely call the AppNavigation engine and pass the declared taskViewModel
                AppNavigation(taskViewModel = taskViewModel)
            }
        }
    }
}
