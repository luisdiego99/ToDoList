package com.example.todolist_v2.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: String,
    val description: String
)

//package com.example.todolist_v2.model
//
//data class Task(
//    val title: String,
//    val category: String,
//    val description: String,
//    val isCompleted: Boolean = false
//)
