package com.example.todolist_v2.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist_v2.model.Task

@Composable
fun TaskCard(
    task: Task,
    onChecked: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = task.title, style = MaterialTheme.typography.titleMedium)
                Text(text = task.category)
                Text(text = task.description)
            }

            Checkbox(
                checked = false,
                onCheckedChange = { onChecked() }
            )
        }
    }
}
