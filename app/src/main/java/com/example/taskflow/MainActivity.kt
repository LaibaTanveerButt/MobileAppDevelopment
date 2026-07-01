package com.example.taskflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.taskflow.task.AppNavigation // 👈 Safe Explicit Navigation Import
import com.example.taskflow.task.tasks.TaskViewModel // 👈 Safe Explicit ViewModel Import
import com.example.taskflow.ui.theme.TaskFlowTheme
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {

    // Assuming your viewmodel instantiation looks like this
    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskFlowTheme {
                // 🧠 FIX: Generate the state-managed navigation engine here
                val navController = rememberNavController()

                // 🚀 Pass BOTH required parameters to your navigation graph
                AppNavigation(
                    navController = navController,
                    taskViewModel = taskViewModel
                )
            }
        }
    }
}
