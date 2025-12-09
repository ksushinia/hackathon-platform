// Интерфейс EventService описывает набор операций для работы с сущностью Event.
// Он отделяет логику бизнес-процессов от контроллеров и репозитория, обеспечивая единый контракт для работы с мероприятиями.
// Основные функции включают:
// 1. findAll, findById — получение всех мероприятий или конкретного по ID.
// 2. save, deleteById — создание/обновление и удаление мероприятий.
// 3. findByStatus, findUpcomingEvents, searchByName — фильтрация и поиск по статусу, дате или имени.
// 4. updateEventStatus — обновление статуса мероприятия.
// 5. isRegistrationOpen — проверка, открыта ли регистрация на мероприятие.
// 6. countParticipants — получение количества участников мероприятия.
// Использование интерфейса позволяет легко заменять реализацию и упрощает тестирование.


package com.kseniiashinkar.hackathon_platform.service

import com.kseniiashinkar.hackathon_platform.entity.Event
import com.kseniiashinkar.hackathon_platform.entity.EventStatus

interface EventService {
    fun findAll(): List<Event>
    fun findById(id: Long): Event?
    fun save(event: Event): Event
    fun deleteById(id: Long)
    fun findByStatus(status: EventStatus): List<Event>
    fun findUpcomingEvents(): List<Event>
    fun searchByName(name: String): List<Event>
    fun updateEventStatus(eventId: Long, newStatus: EventStatus): Event
    fun isRegistrationOpen(eventId: Long): Boolean
    fun countParticipants(eventId: Long): Int
}