package com.example.taskflow.task.tasks

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    // 🔑 SharedPreferences configuration properties
    private val sharedPreferences = application.getSharedPreferences("taskflow_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    private val _tasks = MutableStateFlow<List<TaskItem>>(listOf())

    // 📡 Live state pipeline checking deadlines in real-time
    val tasks: StateFlow<List<TaskItem>> = _tasks.asStateFlow()

    init {
        loadTasksFromStorage() // 📥 Load saved tasks the exact moment the app opens
    }

    // 🏷️ Dynamically extracts all current distinct categories from your live state
    val existingCategories: List<String>
        get() = _tasks.value
            .map { it.category }
            .filter { it.isNotBlank() }
            .distinct()

    // 📥 Loads text from hardware storage and parses it back into task items
    private fun loadTasksFromStorage() {
        val jsonString = sharedPreferences.getString("saved_tasks_key", null)
        if (!jsonString.isNullOrEmpty()) {
            try {
                val type = object : TypeToken<List<TaskItem>>() {}.type
                val loadedList: List<TaskItem> = gson.fromJson(jsonString, type)

                // Recalculate status (Pending vs Delayed) on startup
                _tasks.value = loadedList.map { verifyTaskStatus(it) }
            } catch (e: Exception) {
                _tasks.value = emptyList()
            }
        }
    }

    // 💾 Saves the active list to persistent phone memory
    private fun saveTasksToStorage(currentList: List<TaskItem>) {
        val jsonString = gson.toJson(currentList)
        sharedPreferences.edit().putString("saved_tasks_key", jsonString).apply()
    }

    // ⏰ Helper method checking if a deadline has already passed
    private fun verifyTaskStatus(task: TaskItem): TaskItem {
        if (task.status == "Pending" || task.status.isBlank()) {
            try {
                val currentTime = Date()
                val sdf = SimpleDateFormat("yyyy-M-d 'at' h:mm a", Locale.getDefault())
                val deadlineDate = sdf.parse(task.deadline)

                if (deadlineDate != null && deadlineDate.before(currentTime)) {
                    return task.copy(status = "Delayed") // 🔴 Mark delayed automatically
                }
            } catch (e: Exception) {
                // Fallback state if deadline format doesn't parse cleanly
            }
        }
        return task
    }

    // Task Creation Handler
    fun addTask(title: String, category: String, priority: String, deadline: String) {
        val newTask = TaskItem(
            id = System.currentTimeMillis().toString(),
            title = title,
            category = category,
            priority = priority,
            deadline = deadline,
            status = "Pending"
        )
        val updatedList = _tasks.value + verifyTaskStatus(newTask)
        _tasks.value = updatedList
        saveTasksToStorage(updatedList) // Save updates immediately
    }

    // Task Modification Handler
    fun updateTask(updatedTask: TaskItem) {
        val updatedList = _tasks.value.map { existingTask ->
            if (existingTask.id == updatedTask.id) verifyTaskStatus(updatedTask) else existingTask
        }
        _tasks.value = updatedList
        saveTasksToStorage(updatedList) // Save updates immediately
    }

    // Task Deletion Handler (Links perfectly to your check circle buttons!)
    fun deleteTask(taskItem: TaskItem) {
        val updatedList = _tasks.value.filter { it.id != taskItem.id }
        _tasks.value = updatedList
        saveTasksToStorage(updatedList) // Save updates immediately
    }
}
