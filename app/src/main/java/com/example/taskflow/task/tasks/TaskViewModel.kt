package com.example.taskflow.task.tasks

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel : ViewModel() {

    // 🌊 Reactive State stream initializing sample structures
    private val _tasks = MutableStateFlow<List<TaskItem>>(
        listOf(
            TaskItem("1", "Design Figma Wireframes", "Design", "High", "2026-07-05"),
            TaskItem("2", "Setup MVVM Navigation Graph", "Engineering", "Medium", "2026-07-10")
        )
    )
    val tasks: StateFlow<List<TaskItem>> = _tasks.asStateFlow()

    // 🚀 Adds a new task structure instantly to the state engine list
    fun addTask(title: String, category: String, priority: String, deadline: String) {
        val newTask = TaskItem(
            id = System.currentTimeMillis().toString(),
            title = title,
            category = category,
            priority = priority,
            deadline = deadline
        )
        _tasks.value = _tasks.value + newTask
    }
}
