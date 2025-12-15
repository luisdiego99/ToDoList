package com.example.todolist_v2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun ToDoListTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        content = content
    )
}
