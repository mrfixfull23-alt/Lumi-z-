package com.lumiz.editor.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.lumiz.editor.data.database.entity.TimelineItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TimelineItemDao {
    @Insert
    suspend fun insert(item: TimelineItemEntity): Long

    @Update
    suspend fun update(item: TimelineItemEntity)

    @Delete
    suspend fun delete(item: TimelineItemEntity)

    @Query("SELECT * FROM timeline_items WHERE id = :id")
    suspend fun getItemById(id: Long): TimelineItemEntity?

    @Query("SELECT * FROM timeline_items WHERE projectId = :projectId ORDER BY trackIndex, startTimeMs")
    fun getTimelineItems(projectId: Long): Flow<List<TimelineItemEntity>>

    @Query("SELECT * FROM timeline_items WHERE projectId = :projectId AND type = :type ORDER BY trackIndex, startTimeMs")
    fun getTimelineItemsByType(projectId: Long, type: String): Flow<List<TimelineItemEntity>>

    @Query("SELECT * FROM timeline_items WHERE projectId = :projectId AND trackIndex = :trackIndex ORDER BY startTimeMs")
    fun getTrackItems(projectId: Long, trackIndex: Int): Flow<List<TimelineItemEntity>>

    @Query("DELETE FROM timeline_items WHERE projectId = :projectId")
    suspend fun deleteProjectItems(projectId: Long)

    @Query("DELETE FROM timeline_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT COUNT(*) FROM timeline_items WHERE projectId = :projectId")
    fun getItemCount(projectId: Long): Flow<Int>
}
