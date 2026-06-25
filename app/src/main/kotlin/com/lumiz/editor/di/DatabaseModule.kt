package com.lumiz.editor.di

import android.content.Context
import androidx.room.Room
import com.lumiz.editor.data.database.AppDatabase
import com.lumiz.editor.data.database.dao.ProjectDao
import com.lumiz.editor.data.database.dao.TimelineItemDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "lumiz_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideProjectDao(database: AppDatabase): ProjectDao {
        return database.projectDao()
    }

    @Provides
    @Singleton
    fun provideTimelineItemDao(database: AppDatabase): TimelineItemDao {
        return database.timelineItemDao()
    }
}
