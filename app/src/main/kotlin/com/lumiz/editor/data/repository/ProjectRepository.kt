package com.lumiz.editor.data.repository

import com.lumiz.editor.data.database.dao.ProjectDao
import com.lumiz.editor.data.database.entity.ProjectEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProjectRepository @Inject constructor(
    private val projectDao: ProjectDao
) {
    suspend fun createProject(name: String, description: String = ""): Long {
        val project = ProjectEntity(
            name = name,
            description = description
        )
        return projectDao.insert(project)
    }

    suspend fun updateProject(project: ProjectEntity) {
        projectDao.update(project)
    }

    suspend fun deleteProject(id: Long) {
        projectDao.deleteById(id)
    }

    suspend fun archiveProject(id: Long) {
        projectDao.archiveProject(id)
    }

    suspend fun getProjectById(id: Long): ProjectEntity? {
        return projectDao.getProjectById(id)
    }

    fun getAllProjects(): Flow<List<ProjectEntity>> {
        return projectDao.getAllProjects()
    }

    fun getRecentProjects(limit: Int = 10): Flow<List<ProjectEntity>> {
        return projectDao.getRecentProjects(limit)
    }

    fun getArchivedProjects(): Flow<List<ProjectEntity>> {
        return projectDao.getArchivedProjects()
    }

    fun getProjectCount(): Flow<Int> {
        return projectDao.getProjectCount()
    }
}
