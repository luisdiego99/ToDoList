package com.example.todolist_v2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.todolist_v2.navigation.NavGraph
import com.example.todolist_v2.viewmodel.TaskViewModel
import androidx.lifecycle.ViewModelProvider


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            val taskViewModel: TaskViewModel =
                viewModel(factory = ViewModelProvider.AndroidViewModelFactory(application))


            NavGraph(
                navController = navController,
                taskViewModel = taskViewModel
            )
        }
    }
}
