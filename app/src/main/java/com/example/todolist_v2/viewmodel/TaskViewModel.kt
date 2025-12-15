package com.example.todolist_v2.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.todolist_v2.model.Task

class TaskViewModel : ViewModel() {

    // Compose-aware observable list
    private val _tasks = mutableStateListOf<Task>()
    val tasks: List<Task> = _tasks

    fun addTask(
        title: String,
        category: String,
        description: String
    ) {
        _tasks.add(
            Task(
                title = title,
                category = category,
                description = description
            )
        )
    }

    fun removeTask(task: Task) {
        _tasks.remove(task)
    }

    fun markCompleted(task: Task) {
        _tasks.remove(task)
    }
}
