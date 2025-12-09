// Репозиторий ProjectRepository предоставляет методы для работы с сущностью Project в базе данных.
// Наследуется от JpaRepository, что обеспечивает стандартные CRUD операции.
// Дополнительно реализованы кастомные методы:
// 1. findByTeamId — получить все проекты, принадлежащие конкретной команде.
// 2. findByStatus — получить проекты по их статусу (IN_PROGRESS, SUBMITTED и т.д.).
// 3. findByTeamEventId — получить проекты, связанные с конкретным мероприятием через команду.
// 4. findByNameContainingIgnoreCase — поиск проектов по названию без учета регистра.
// 5. findByTeamIn — получить проекты для списка команд, удобно для агрегации проектов нескольких команд.


package com.kseniiashinkar.hackathon_platform.repository

import com.kseniiashinkar.hackathon_platform.entity.Project
import com.kseniiashinkar.hackathon_platform.entity.ProjectStatus
import com.kseniiashinkar.hackathon_platform.entity.Team
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ProjectRepository : JpaRepository<Project, Long> {

    // Найти проекты по команде
    fun findByTeamId(teamId: Long): List<Project>

    // Найти проекты по статусу
    fun findByStatus(status: ProjectStatus): List<Project>

    // Найти проекты по мероприятию
    fun findByTeamEventId(eventId: Long): List<Project>

    // Найти проекты по названию (поиск)
    fun findByNameContainingIgnoreCase(name: String): List<Project>

    // Найти все проекты для списка команд
    fun findByTeamIn(teams: List<Team>): List<Project>
}