package com.lumiz.editor.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.lumiz.editor.ui.theme.SurfaceLight

@Composable
fun GlassmorphismPanel(
    modifier: Modifier = Modifier,
    cornerRadius: Int = 16,
    backgroundColor: Color = SurfaceLight.copy(alpha = 0.8f),
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius.dp))
            .background(backgroundColor),
        color = backgroundColor,
        shape = RoundedCornerShape(cornerRadius.dp),
        shadowElevation = 8.dp
    ) {
        content()
    }
}
