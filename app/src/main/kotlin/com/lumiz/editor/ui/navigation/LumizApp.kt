package com.lumiz.editor.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lumiz.editor.ui.screens.editor.EditorScreen
import com.lumiz.editor.ui.screens.home.HomeScreen
import com.lumiz.editor.ui.screens.templates.TemplatesScreen

@Composable
fun LumizApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(
            route = Screen.Editor.route,
            arguments = listOf(
                navArgument("projectId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getLong("projectId") ?: return@composable
            EditorScreen(
                projectId = projectId,
                navController = navController
            )
        }

        composable(Screen.Templates.route) {
            TemplatesScreen(navController = navController)
        }
    }
}
