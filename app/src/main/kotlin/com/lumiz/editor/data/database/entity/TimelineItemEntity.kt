package com.lumiz.editor.data.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(
    tableName = "timeline_items",
    foreignKeys = [
        ForeignKey(
            entity = ProjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class TimelineItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val projectId: Long,
    val type: String, // VIDEO, AUDIO, TEXT, STICKER, EFFECT
    val filePath: String? = null,
    val trackIndex: Int = 0,
    val startTimeMs: Long = 0L,
    val durationMs: Long = 0L,
    val speedFactor: Float = 1f,
    val volume: Float = 1f,
    val opacity: Float = 1f,
    val blendMode: String = "normal",
    val content: String? = null, // for text
    val properties: String? = null, // JSON for effects/styles
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)
