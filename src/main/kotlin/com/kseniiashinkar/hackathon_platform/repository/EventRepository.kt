// Репозиторий EventRepository предоставляет методы для работы с сущностью Event в базе данных.
// Наследуется от JpaRepository, что обеспечивает стандартные CRUD операции.
// Дополнительно реализованы кастомные методы:
// 1. findByStatus — получить список мероприятий по их статусу (UPCOMING, ONGOING и т.д.).
// 2. findByStartDateAfter — получить все предстоящие мероприятия, где дата начала позже текущей.
// 3. findByNameContainingIgnoreCase — поиск мероприятий по названию без учета регистра.
// 4. findEventsBetweenDates — поиск мероприятий в заданном диапазоне дат с использованием JPQL запроса.
// 5. existsByName — проверка, существует ли мероприятие с указанным названием.


package com.kseniiashinkar.hackathon_platform.repository

import com.kseniiashinkar.hackathon_platform.entity.Event
import com.kseniiashinkar.hackathon_platform.entity.EventStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface EventRepository : JpaRepository<Event, Long> {

    // Найти мероприятия по статусу
    fun findByStatus(status: EventStatus): List<Event>

    // Найти предстоящие мероприятия (дата начала в будущем)
    fun findByStartDateAfter(currentDate: LocalDateTime): List<Event>

    // Найти мероприятия по названию (поиск)
    fun findByNameContainingIgnoreCase(name: String): List<Event>

    // Найти мероприятия в определенном временном диапазоне
    @Query("SELECT e FROM Event e WHERE e.startDate BETWEEN :start AND :end")
    fun findEventsBetweenDates(
        @Param("start") start: LocalDateTime,
        @Param("end") end: LocalDateTime
    ): List<Event>

    // Проверить существует ли мероприятие с таким названием
    fun existsByName(name: String): Boolean
}