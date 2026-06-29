package com.example.taskflow.ui.task

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// A simple data blueprint for a single Task
data class TaskItem(val id: Int, val title: String, val isCompleted: Boolean)

class TaskViewModel : ViewModel() {

    // 1. WHY: We use MutableStateFlow to hold a reactive list of tasks.
    // WHERE: This is private so the UI cannot accidentally modify it directly.
    private val _tasks = MutableStateFlow<List<TaskItem>>(emptyList())

    // 2. WHY: We expose a read-only stream to the UI.
    // WHERE: The UI observes this. If the data changes, the UI automatically redraws.
    val tasks: StateFlow<List<TaskItem>> = _tasks.asStateFlow()

    private var nextId = 1

    // 3. WHY: Functions drive the "Events" from the UI.
    // WHERE: Called when the user clicks "Add Task".
    fun addTask(title: String) {
        if (title.isBlank()) return
        val newTask = TaskItem(id = nextId++, title = title, isCompleted = false)
        _tasks.value = _tasks.value + newTask
    }

    // WHERE: Called when a user checks a task box.
    fun toggleTaskCompletion(taskId: Int) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = !task.isCompleted) else task
        }
    }
}
