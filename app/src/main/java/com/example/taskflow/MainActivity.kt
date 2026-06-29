package com.example.taskflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.taskflow.ui.theme.TaskFlowTheme
import androidx.compose.runtime.remember
import com.example.taskflow.ui.task.TaskScreen
import com.example.taskflow.ui.task.TaskViewModel
// Replace "TaskFlowTheme" below with the actual name of your theme
// Check your ui.theme/Theme.kt file if you aren't sure of its exact name
import com.example.taskflow.ui.theme.TaskFlowTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // 1. Wrap your app in your project's actual theme wrapper
            TaskFlowTheme {
                // 2. Initialize the ViewModel logic holder
                val viewModel = remember { TaskViewModel() }

                // 3. Render your actual UI screen file and pass the viewModel to it
                TaskScreen(viewModel = viewModel)
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TaskFlowTheme {
        Greeting("Android")
    }
}