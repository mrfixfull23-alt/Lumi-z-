package com.lumiz.editor.ui.screens.editor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.lumiz.editor.ui.theme.SurfaceDark
import com.lumiz.editor.ui.theme.SurfaceLight
import com.lumiz.editor.ui.theme.TextPrimary

@Composable
fun EditorScreen(
    projectId: Long,
    navController: NavController,
    viewModel: EditorViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(projectId) {
        viewModel.loadProject(projectId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceDark)
    ) {
        // Top Toolbar
        EditorToolbar(
            projectName = uiState.project?.name ?: "Untitled",
            onBack = { navController.popBackStack() }
        )

        // Preview Area
        PreviewArea(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        // Timeline Area
        TimelineArea(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(8.dp),
            timelineItems = uiState.timelineItems,
            onItemDelete = { viewModel.deleteTimelineItem(it) }
        )

        // Bottom Tools Tray
        ToolsTray(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )
    }
}

@Composable
fun EditorToolbar(
    projectName: String,
    onBack: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceLight)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = TextPrimary
            )
        }
        Text(
            text = projectName,
            color = TextPrimary
        )
        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More",
                tint = TextPrimary
            )
        }
    }
}

@Composable
fun PreviewArea(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(SurfaceDark),
        contentAlignment = Alignment.Center
    ) {
        Text("Preview", color = TextPrimary)
    }
}

@Composable
fun TimelineArea(
    modifier: Modifier = Modifier,
    timelineItems: List<com.lumiz.editor.data.database.entity.TimelineItemEntity> = emptyList(),
    onItemDelete: (Long) -> Unit = {}
) {
    Box(
        modifier = modifier.background(SurfaceLight),
        contentAlignment = Alignment.Center
    ) {
        if (timelineItems.isEmpty()) {
            Text("No timeline items", color = TextPrimary)
        } else {
            Text("Timeline: ${timelineItems.size} items", color = TextPrimary)
        }
    }
}

@Composable
fun ToolsTray(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.background(SurfaceLight),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, "Effects", tint = TextPrimary) }
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, "Text", tint = TextPrimary) }
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, "Stickers", tint = TextPrimary) }
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, "Music", tint = TextPrimary) }
    }
}
