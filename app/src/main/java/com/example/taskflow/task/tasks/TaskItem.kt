package com.example.taskflow.task.tasks // 🧠 Double-check that this path matches your folder tree!

// 🚀 Core blueprint representing a full real-world task item
data class TaskItem(
    val id: String,
    val title: String,
    val category: String,
    val priority: String,
    val deadline: String
)
