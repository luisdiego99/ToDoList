package com.example.todolist_v2.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("task_store")

class TaskDataStore(private val context: Context) {

    private val TASKS_KEY = stringPreferencesKey("tasks_json")

    val tasksFlow = context.dataStore.data.map { prefs ->
        prefs[TASKS_KEY] ?: "[]"
    }

    suspend fun saveTasks(json: String) {
        context.dataStore.edit { prefs ->
            prefs[TASKS_KEY] = json
        }
    }
}
