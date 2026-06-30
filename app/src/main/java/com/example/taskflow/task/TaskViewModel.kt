package com.example.taskflow.ui.task

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel : ViewModel() {

    // Internal mutable state flow to manipulate data privately
    private val _tasks = MutableStateFlow<List<TaskItem>>(emptyList())

    // Read-only public stream exposed safely to the UI layer
    val tasks: StateFlow<List<TaskItem>> = _tasks.asStateFlow()

    private var nextId = 1

    // Add a new item to our state stream
    fun addTask(title: String) {
        val newTask = TaskItem(
            id = nextId++,
            title = title,
            isCompleted = false
        )
        _tasks.value = _tasks.value + newTask
    }

    // Toggle the checkbox boolean status
    fun toggleTaskCompletion(taskId: Int, isCompleted: Boolean) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = isCompleted)
            } else {
                task
            }
        }
    }
}
