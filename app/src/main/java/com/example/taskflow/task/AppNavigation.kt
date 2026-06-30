package com.example.taskflow.ui

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.taskflow.ui.task.TaskScreen
import com.example.taskflow.ui.task.TaskViewModel

@Composable
fun AppNavigation(taskViewModel: TaskViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash" // Root landing screen
    ) {
        // Destination A: Splash Pane
        composable("splash") {
            SplashScreen(onGetStartedClick = {
                navController.navigate("signup")
            })
        }

        // Destination B: Sign Up Interface
        composable("signup") {
            SignUpScreen(onAccountCreated = { name ->
                // Type safe routing injection to forward user data profile across backstack
                navController.navigate("dashboard/$name") {
                    // Wipe the splash/auth pipeline clean so back-press won't break the user session
                    popUpTo("splash") { inclusive = true }
                }
            })
        }

        // Destination C: Dynamic Profile Dashboard
        composable(
            route = "dashboard/{userName}",
            arguments = listOf(navArgument("userName") { type = NavType.StringType })
        ) { backStackEntry ->
            val user = backStackEntry.arguments?.getString("userName") ?: "User"
            TaskScreen(userName = user, viewModel = taskViewModel)
        }
    }
}
