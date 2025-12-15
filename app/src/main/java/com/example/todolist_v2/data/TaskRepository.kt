package com.example.todolist_v2.data

import android.content.Context
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import com.example.todolist_v2.model.Task
import java.io.File

class TaskRepository(private val context: Context) {

    private val file = File(context.filesDir, "tasks.json")

    fun loadTasks(): List<Task> {
        if (!file.exists()) return emptyList()
        return Json.decodeFromString(file.readText())
    }

    fun saveTasks(tasks: List<Task>) {
        file.writeText(Json.encodeToString(tasks))
    }
}
