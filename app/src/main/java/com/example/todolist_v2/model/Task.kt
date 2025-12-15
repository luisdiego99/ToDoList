package com.example.todolist_v2.model

data class Task(
    val title: String,
    val category: String,
    val description: String,
    val isCompleted: Boolean = false
)
