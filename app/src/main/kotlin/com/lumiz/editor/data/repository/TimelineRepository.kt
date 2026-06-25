package com.lumiz.editor.data.repository

import com.lumiz.editor.data.database.dao.TimelineItemDao
import com.lumiz.editor.data.database.entity.TimelineItemEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TimelineRepository @Inject constructor(
    private val timelineItemDao: TimelineItemDao
) {
    suspend fun addTimelineItem(item: TimelineItemEntity): Long {
        return timelineItemDao.insert(item)
    }

    suspend fun updateTimelineItem(item: TimelineItemEntity) {
        timelineItemDao.update(item)
    }

    suspend fun deleteTimelineItem(id: Long) {
        timelineItemDao.deleteById(id)
    }

    suspend fun deleteProjectTimeline(projectId: Long) {
        timelineItemDao.deleteProjectItems(projectId)
    }

    fun getTimelineItems(projectId: Long): Flow<List<TimelineItemEntity>> {
        return timelineItemDao.getTimelineItems(projectId)
    }

    fun getTimelineItemsByType(projectId: Long, type: String): Flow<List<TimelineItemEntity>> {
        return timelineItemDao.getTimelineItemsByType(projectId, type)
    }

    fun getTrackItems(projectId: Long, trackIndex: Int): Flow<List<TimelineItemEntity>> {
        return timelineItemDao.getTrackItems(projectId, trackIndex)
    }

    fun getItemCount(projectId: Long): Flow<Int> {
        return timelineItemDao.getItemCount(projectId)
    }
}
