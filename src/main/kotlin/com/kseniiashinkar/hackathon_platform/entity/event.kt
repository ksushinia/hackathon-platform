// Сущность Event представляет мероприятие в системе.
// Содержит основные поля: имя, описание, даты начала и окончания, локацию,
// максимальное количество участников и текущий статус (EventStatus).
// Поле participantCount хранит число участников, а createdAt — дату создания записи.
// Связь с командами реализована через OneToMany, каждая команда принадлежит событию.
// Конструктор без id упрощает создание новых объектов перед сохранением в БД.
// EventStatus — перечисление возможных состояний мероприятия: предстоящее,
// текущее, завершённое или отменённое.


package com.kseniiashinkar.hackathon_platform.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "events")
class Event(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    var name: String,

    @Column(columnDefinition = "TEXT")
    var description: String,

    @Column(name = "start_date", nullable = false)
    var startDate: LocalDateTime,

    @Column(name = "end_date", nullable = false)
    var endDate: LocalDateTime,

    @Column(name = "location")
    var location: String? = null,

    @Column(name = "max_participants")
    var maxParticipants: Int = 100,

    @Enumerated(EnumType.STRING)
    var status: EventStatus = EventStatus.UPCOMING,

    // Добавляем недостающее поле
    @Column(nullable = false)
    val participantCount: Int = 0,

    @Column(name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @OneToMany(mappedBy = "event", cascade = [CascadeType.ALL])
    var teams: MutableList<Team> = mutableListOf()
) {
    // Конструктор без id для удобства создания
    constructor(
        name: String,
        description: String,
        startDate: LocalDateTime,
        endDate: LocalDateTime,
        location: String? = null,
        maxParticipants: Int = 100
    ) : this(
        id = 0,
        name = name,
        description = description,
        startDate = startDate,
        endDate = endDate,
        location = location,
        maxParticipants = maxParticipants
    )
}

enum class EventStatus {
    UPCOMING, ONGOING, COMPLETED, CANCELLED
}