// Репозиторий TeamRepository управляет сущностью Team и предоставляет стандартные CRUD операции через JpaRepository.
// Дополнительно реализованы методы для работы с командами в контексте мероприятий и участников:
// 1. findByEventId — получить все команды конкретного мероприятия.
// 2. findByInviteCode — найти команду по уникальному инвайт-коду.
// 3. existsByNameAndEventId — проверить уникальность имени команды в рамках мероприятия.
// 4. findByNameContainingIgnoreCase — поиск команд по части названия, игнорируя регистр.
// 5. findTeamsWithMemberCountByEventId — получить команды вместе с количеством участников (используется LEFT JOIN для учета пустых команд).
// 6. findByEventIdAndUser — получить команды конкретного пользователя в конкретном мероприятии.
// 7. findByEventIdWithMembers — загрузить команды с их участниками сразу (FETCH JOIN для избежания N+1 запроса).
// 8. findByMembers_User — получить все команды, в которых состоит данный пользователь.


package com.kseniiashinkar.hackathon_platform.repository

import com.kseniiashinkar.hackathon_platform.entity.Team
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import com.kseniiashinkar.hackathon_platform.entity.User

@Repository
interface TeamRepository : JpaRepository<Team, Long> {

    // Найти команды по мероприятию
    fun findByEventId(eventId: Long): List<Team>

    // Найти команду по инвайт-коду
    fun findByInviteCode(inviteCode: String): Team?

    // Проверить существует ли команда с таким именем в мероприятии
    fun existsByNameAndEventId(name: String, eventId: Long): Boolean

    // Найти команды по названию (поиск)
    fun findByNameContainingIgnoreCase(name: String): List<Team>

    // Найти команды с количеством участников
    @Query("""
        SELECT t, COUNT(tm) as memberCount 
        FROM Team t LEFT JOIN t.members tm 
        WHERE t.event.id = :eventId 
        GROUP BY t
    """)
    fun findTeamsWithMemberCountByEventId(@Param("eventId") eventId: Long): List<Array<Any>>

    // Найти команды, в которых состоит конкретный пользователь
    @Query("SELECT t FROM Team t JOIN t.members m WHERE m.user = :user AND t.event.id = :eventId")
    fun findByEventIdAndUser(@Param("eventId") eventId: Long, @Param("user") user: User): List<Team>

    // Найти команды по событию с участниками
    @Query("SELECT t FROM Team t LEFT JOIN FETCH t.members WHERE t.event.id = :eventId")
    fun findByEventIdWithMembers(@Param("eventId") eventId: Long): List<Team>

    fun findByMembers_User(user: User): List<Team>
}