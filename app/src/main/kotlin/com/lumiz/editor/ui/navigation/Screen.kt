package com.lumiz.editor.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Editor : Screen("editor/{projectId}") {
        fun createRoute(projectId: Long) = "editor/$projectId"
    }
    object MediaPicker : Screen("media_picker")
    object Export : Screen("export/{projectId}") {
        fun createRoute(projectId: Long) = "export/$projectId"
    }
    object Settings : Screen("settings")
    object Templates : Screen("templates")
}
