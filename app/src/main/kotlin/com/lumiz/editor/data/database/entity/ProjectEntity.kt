package com.lumiz.editor.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val thumbnailPath: String? = null,
    val duration: Long = 0L, // milliseconds
    val width: Int = 1080,
    val height: Int = 1920,
    val fps: Int = 30,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val isArchived: Boolean = false
)
