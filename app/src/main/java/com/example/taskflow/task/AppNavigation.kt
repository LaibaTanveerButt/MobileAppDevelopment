package com.example.taskflow.task

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.taskflow.task.auth.LoginScreen
import com.example.taskflow.task.auth.SignUpScreen
import com.example.taskflow.task.dashboard.DashboardScreen
import com.example.taskflow.task.dashboard.TaskListScreen
import com.example.taskflow.task.dashboard.TaskDetailsScreen
import com.example.taskflow.task.dashboard.NotificationsScreen
import com.example.taskflow.task.dashboard.ProfileHubScreen
import com.example.taskflow.task.dashboard.EditTaskScreen
import com.example.taskflow.task.tasks.TaskViewModel
import com.example.taskflow.task.tasks.TaskScreen

object ScreenRoutes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val SIGN_UP = "sign_up"
    const val DASHBOARD = "dashboard"
    const val TASK_LIST = "task_list"
    const val TASK_DETAILS = "task_details/{taskId}"
    const val NOTIFICATIONS = "notifications"
    const val PROFILE = "profile"
    const val CREATE_TASK = "create_task"
    const val EDIT_TASK = "edit_task/{taskId}" // ✅ FIXED: Patched string typo
}

@Composable
fun AppNavigation(viewModel: TaskViewModel) {
    val navController = rememberNavController()
    val context = androidx.compose.ui.platform.LocalContext.current

    // 🔑 Access the same shared preferences file used by your TaskViewModel
    val sharedPrefs = remember { context.getSharedPreferences("taskflow_prefs", android.content.Context.MODE_PRIVATE) }

    // 📥 Load the customized name from disk layout on startup, falling back to "Guest User" if empty
    var globallySharedUsername by remember {
        mutableStateOf(sharedPrefs.getString("saved_username_key", "Guest User") ?: "Guest User")
    }

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.SPLASH
    ) {
        // ⏱️ Splash Screen
        composable(ScreenRoutes.SPLASH) {
            SplashScreen(
                onTimeout = {
                    navController.navigate(ScreenRoutes.LOGIN) {
                        popUpTo(ScreenRoutes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        // 🔑 Login Screen
        composable(ScreenRoutes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    val defaultLoginName = "User"
                    globallySharedUsername = defaultLoginName
                    sharedPrefs.edit().putString("saved_username_key", defaultLoginName).apply() // 💾 Persist

                    navController.navigate(ScreenRoutes.DASHBOARD) {
                        popUpTo(ScreenRoutes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate(ScreenRoutes.SIGN_UP)
                },
                onContinueAsGuest = {
                    val guestName = "Guest"
                    globallySharedUsername = guestName
                    sharedPrefs.edit().putString("saved_username_key", guestName).apply() // 💾 Persist

                    navController.navigate(ScreenRoutes.DASHBOARD) {
                        popUpTo(ScreenRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        // 🔑 Sign Up Screen Route
        composable(ScreenRoutes.SIGN_UP) {
            SignUpScreen(
                onSignUpSuccess = { registeredName ->
                    val customName = if (registeredName.isNotBlank()) registeredName else "New User"
                    globallySharedUsername = customName
                    sharedPrefs.edit().putString("saved_username_key", customName).apply() // 💾 Persist

                    navController.navigate(ScreenRoutes.DASHBOARD) {
                        popUpTo(ScreenRoutes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // 🏠 Main Dashboard Hub Route
        composable(ScreenRoutes.DASHBOARD) {
            DashboardScreen(
                username = globallySharedUsername,
                viewModel = viewModel,
                onNavigateToCreateTask = { navController.navigate(ScreenRoutes.CREATE_TASK) },
                onNavigateToProfile = { navController.navigate(ScreenRoutes.PROFILE) },
                onNavigateToNotifications = { navController.navigate(ScreenRoutes.NOTIFICATIONS) },
                onNavigateToTaskList = { navController.navigate(ScreenRoutes.TASK_LIST) }
            )
        }

        // 📋 Task Listing Screen Route
        composable(ScreenRoutes.TASK_LIST) {
            TaskListScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToTaskDetails = { id ->
                    navController.navigate("task_details/$id")
                }
            )
        }

        // 🔍 Task Details Screen Route
        composable(
            route = ScreenRoutes.TASK_DETAILS,
            arguments = listOf(navArgument("taskId") { type = NavType.StringType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
            TaskDetailsScreen(
                taskId = taskId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEditTask = { id ->
                    navController.navigate("edit_task/$id")
                }
            )
        }

        // 🔔 Notifications Screen Route
        composable(ScreenRoutes.NOTIFICATIONS) {
            NotificationsScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // 👤 Profile Hub Route
        composable(ScreenRoutes.PROFILE) {
            ProfileHubScreen(
                currentUsername = globallySharedUsername,
                viewModel = viewModel,
                onUsernameUpdated = { updatedName ->
                    globallySharedUsername = updatedName
                    // 💾 Save the edited profile name permanently to storage on click
                    sharedPrefs.edit().putString("saved_username_key", updatedName).apply()
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // ➕ Task Creation Screen
        composable(ScreenRoutes.CREATE_TASK) {
            TaskScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // ✏️ Edit Task Screen Route
        composable(
            route = ScreenRoutes.EDIT_TASK,
            arguments = listOf(navArgument("taskId") { type = NavType.StringType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
            EditTaskScreen(
                taskId = taskId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

