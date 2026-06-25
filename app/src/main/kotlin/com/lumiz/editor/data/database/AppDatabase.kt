package com.lumiz.editor.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.lumiz.editor.data.database.converters.DateTimeConverters
import com.lumiz.editor.data.database.dao.ProjectDao
import com.lumiz.editor.data.database.dao.TimelineItemDao
import com.lumiz.editor.data.database.entity.ProjectEntity
import com.lumiz.editor.data.database.entity.TimelineItemEntity

@Database(
    entities = [
        ProjectEntity::class,
        TimelineItemEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(DateTimeConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    abstract fun timelineItemDao(): TimelineItemDao
}
