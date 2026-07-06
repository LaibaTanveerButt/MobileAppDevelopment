package com.example.taskflow.task.tasks

data class TaskItem(
    val id: String = System.currentTimeMillis().toString(),
    val title: String,
    val category: String,
    val priority: String,
    val deadline: String,
    val status: String = "Pending"
)
