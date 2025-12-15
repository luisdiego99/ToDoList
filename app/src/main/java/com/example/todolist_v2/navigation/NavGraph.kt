package com.example.todolist_v2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todolist_v2.model.Task
import com.example.todolist_v2.ui.screens.AddEditTaskScreen
import com.example.todolist_v2.ui.screens.TaskListScreen
import com.example.todolist_v2.viewmodel.TaskViewModel


@Composable
fun NavGraph(
    navController: NavHostController,
    taskViewModel: TaskViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.TASK_LIST
    ) {

        composable(Routes.TASK_LIST) {
            TaskListScreen(
                tasks = taskViewModel.tasks,
                onAddClick = { navController.navigate(Routes.ADD_TASK) },
                onTaskChecked = { task ->
                    taskViewModel.markCompleted(task)
                }
            )
        }

        composable(Routes.ADD_TASK) {
            AddEditTaskScreen(
                onSave = { title, category, description ->
                    taskViewModel.addTask(title, category, description)
                    navController.popBackStack()
                }
            )
        }
    }
}
