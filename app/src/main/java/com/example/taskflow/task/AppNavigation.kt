package com.example.taskflow.task

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.taskflow.task.auth.LoginScreen
import com.example.taskflow.task.auth.SignUpScreen
import com.example.taskflow.task.dashboard.DashboardScreen
import com.example.taskflow.task.tasks.TaskViewModel
import com.example.taskflow.task.tasks.TaskScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    taskViewModel: TaskViewModel // 🧠 Passed once from MainActivity to handle real-time state!
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // ⏱️ Destination 1: Splash Screen
        composable(route = "splash") {
            SplashScreen(
                onTimeout = {
                    navController.navigate(route = "login") {
                        popUpTo(route = "splash") { inclusive = true }
                    }
                }
            )
        }

        // 🔐 Destination 2: Login Interface
        composable(route = "login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(route = "dashboard/Developer") {
                        popUpTo(route = "login") { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate(route = "signup")
                },
                onContinueAsGuest = {
                    navController.navigate(route = "dashboard/Guest User") {
                        popUpTo(route = "login") { inclusive = true }
                    }
                }
            )
        }

        // 📝 Destination 3: Sign Up Interface
        composable(route = "signup") {
            SignUpScreen(
                onSignUpSuccess = { name: String -> // 🚀 Fixed type inference explicit declaration
                    navController.navigate(route = "dashboard/$name") {
                        popUpTo(route = "login") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // 📊 Destination 4: Real-Time Dashboard Screen
        composable(
            route = "dashboard/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: "User"

            DashboardScreen(
                username = username,
                viewModel = taskViewModel, // 🚀 FIXED: Injected viewmodel into dashboard parameters
                onNavigateToCreateTask = {
                    navController.navigate(route = "task_screen")
                },
                onNavigateToProfile = {
                    // Reserved for future extensions
                }
            )
        }

        // 📋 Destination 5: Polished Task Creation Screen
        composable(route = "task_screen") {
            TaskScreen(
                viewModel = taskViewModel, // 🚀 FIXED: Injected viewmodel to save data directly
                onNavigateBack = {
                    navController.popBackStack() // Smoothly steps back to see changes live
                }
            )
        }
    }
}
