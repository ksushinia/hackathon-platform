package com.kseniiashinkar.hackathon_platform.controller

import com.fasterxml.jackson.databind.ObjectMapper
import com.kseniiashinkar.hackathon_platform.dto.CreateEventRequest
import com.kseniiashinkar.hackathon_platform.entity.Event
import com.kseniiashinkar.hackathon_platform.entity.EventStatus
import com.kseniiashinkar.hackathon_platform.service.EventService
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Import
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*
import java.time.LocalDateTime
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration // <-- ДОБАВЬТЕ ЭТОТ ИМПОРТ

@WebMvcTest(
    controllers = [EventController::class],
    excludeAutoConfiguration = [SecurityAutoConfiguration::class] // <-- ЭТА СТРОКА ОТКЛЮЧАЕТ SECURITY
)
@Import(EventControllerTest.TestConfig::class)
class EventControllerTest {

    @TestConfiguration
    internal class TestConfig {
        // *** ВОЗВРАЩАЕМ К ПРАВИЛЬНОЙ ВЕРСИИ ***
        @Bean
        fun eventService(): EventService { // <-- ПРЕДОСТАВЛЯЕМ БИН ТИПА ИНТЕРФЕЙСА
            return mock(EventService::class.java) // <-- МОКАЕМ ИНТЕРФЕЙС
        }
    }

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Autowired
    private lateinit var eventService: EventService // <-- ВНЕДРЯЕМ ИНТЕРФЕЙС

    @Test
    fun `should return event by id and status 200`() {
        // Arrange (Подготовка)
        val eventId = 1L
        val event = Event(
            id = eventId,
            name = "Test Hackathon",
            description = "A test event",
            startDate = LocalDateTime.now(),
            endDate = LocalDateTime.now().plusDays(2),
            location = "Online",
            maxParticipants = 50,
            status = EventStatus.UPCOMING // Используем существующий статус
        )
        // Настраиваем поведение мока
        whenever(eventService.findById(eventId)).thenReturn(event)
        whenever(eventService.countParticipants(eventId)).thenReturn(10)

        // Act & Assert (Действие и Проверка)
        mockMvc.perform(get("/api/events/{id}", eventId))
            .andExpect(status().isOk)
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(eventId))
            .andExpect(jsonPath("$.name").value("Test Hackathon"))
            .andExpect(jsonPath("$.participantCount").value(10))
    }

    @Test
    fun `should return status 404 when event not found`() {
        // Arrange
        val eventId = 99L
        whenever(eventService.findById(eventId)).thenReturn(null)

        // Act & Assert
        mockMvc.perform(get("/api/events/{id}", eventId))
            .andExpect(status().isNotFound)
    }

    @Test
    fun `should create new event and return status 201`() {
        // Arrange
        val createRequest = CreateEventRequest(
            name = "New Awesome Event",
            description = "Description here",
            startDate = LocalDateTime.now().plusDays(10),
            endDate = LocalDateTime.now().plusDays(12),
            location = "Remote",
            maxParticipants = 200
        )
        val savedEvent = Event(
            id = 1L,
            name = createRequest.name,
            description = createRequest.description,
            startDate = createRequest.startDate,
            endDate = createRequest.endDate,
            location = createRequest.location,
            maxParticipants = createRequest.maxParticipants
        )

        whenever(eventService.save(any())).thenReturn(savedEvent)

        // Act & Assert
        mockMvc.perform(post("/api/events")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(createRequest)))
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.id").value(1L))
            .andExpect(jsonPath("$.name").value("New Awesome Event"))
    }

    @Test
    fun `should delete event and return status 204`() {
        // Arrange
        val eventId = 1L
        // Для void методов можно не настраивать мок, он по умолчанию ничего не делает

        // Act & Assert
        mockMvc.perform(delete("/api/events/{id}", eventId))
            .andExpect(status().isNoContent)
    }
}