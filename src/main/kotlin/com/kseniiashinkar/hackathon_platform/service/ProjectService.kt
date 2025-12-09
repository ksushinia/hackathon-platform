// ProjectService — интерфейс для работы с сущностью Project.
// Определяет основные операции CRUD и методы поиска/фильтрации проектов.

// 1. findAll, findById — получить все проекты или по конкретному ID.
// 2. save — создать новый проект на основе CreateProjectRequest.
// 3. update — обновить существующий проект по ID.
// 4. deleteById — удалить проект по ID.
// 5. findByTeamId — получить все проекты конкретной команды.
// 6. findByStatus — получить проекты по статусу (IN_PROGRESS, SUBMITTED и т.д.).
// 7. findByTeamEventId — получить проекты по мероприятию через команды.
// 8. searchByName — поиск проектов по частичному совпадению названия.


package com.kseniiashinkar.hackathon_platform.service

import com.kseniiashinkar.hackathon_platform.dto.CreateProjectRequest
import com.kseniiashinkar.hackathon_platform.entity.Project
import com.kseniiashinkar.hackathon_platform.entity.ProjectStatus

interface ProjectService {
    fun findAll(): List<Project>
    fun findById(id: Long): Project?
    fun save(request: CreateProjectRequest): Project
    fun update(id: Long, request: CreateProjectRequest): Project
    fun deleteById(id: Long)
    fun findByTeamId(teamId: Long): List<Project>
    fun findByStatus(status: ProjectStatus): List<Project>
    fun findByTeamEventId(eventId: Long): List<Project>
    fun searchByName(name: String): List<Project>
}