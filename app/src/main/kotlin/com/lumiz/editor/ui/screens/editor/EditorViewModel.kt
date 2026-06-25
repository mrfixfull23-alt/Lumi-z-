package com.lumiz.editor.ui.screens.editor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lumiz.editor.data.database.entity.ProjectEntity
import com.lumiz.editor.data.database.entity.TimelineItemEntity
import com.lumiz.editor.data.repository.ProjectRepository
import com.lumiz.editor.data.repository.TimelineRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EditorUiState(
    val project: ProjectEntity? = null,
    val timelineItems: List<TimelineItemEntity> = emptyList(),
    val currentTimeMs: Long = 0L,
    val isPlaying: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class EditorViewModel @Inject constructor(
    private val projectRepository: ProjectRepository,
    private val timelineRepository: TimelineRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditorUiState())
    val uiState: StateFlow<EditorUiState> = _uiState.asStateFlow()

    fun loadProject(projectId: Long) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)
                val project = projectRepository.getProjectById(projectId)
                _uiState.value = _uiState.value.copy(project = project, isLoading = false)

                if (project != null) {
                    timelineRepository.getTimelineItems(projectId).collect { items ->
                        _uiState.value = _uiState.value.copy(timelineItems = items)
                    }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message, isLoading = false)
            }
        }
    }

    fun addTimelineItem(item: TimelineItemEntity) {
        viewModelScope.launch {
            try {
                timelineRepository.addTimelineItem(item)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun deleteTimelineItem(itemId: Long) {
        viewModelScope.launch {
            try {
                timelineRepository.deleteTimelineItem(itemId)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            }
        }
    }

    fun togglePlayback() {
        _uiState.value = _uiState.value.copy(isPlaying = !_uiState.value.isPlaying)
    }

    fun setCurrentTime(timeMs: Long) {
        _uiState.value = _uiState.value.copy(currentTimeMs = timeMs)
    }
}
