package com.example.todolist_v2.model

import java.util.UUID

data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: String,
    val description: String,
    val isCompleted: Boolean = false
)
