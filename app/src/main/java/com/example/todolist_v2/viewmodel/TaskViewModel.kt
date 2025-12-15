package com.example.todolist_v2.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.todolist_v2.model.Task

class TaskViewModel : ViewModel() {

    // Compose-aware observable list
    private val _tasks = mutableStateListOf<Task>()
    val tasks: List<Task> = _tasks

    // Add a task
    fun addTask(title: String, category: String, description: String) {
        _tasks.add(
            Task(
                title = title,
                category = category,
                description = description
            )
        )
    }

    // Remove a task
    fun removeTask(task: Task) {
        _tasks.remove(task)
    }

    // Mark task completed (removes from list for now)
    fun markCompleted(task: Task) {
        _tasks.remove(task)
    }

    // ✅ Helper for persistence
    fun getTasksForSaving(): List<Task> = _tasks.toList() // plain list

    fun loadTasksFromStorage(savedTasks: List<Task>) {
        _tasks.clear()
        _tasks.addAll(savedTasks)
    }
}
