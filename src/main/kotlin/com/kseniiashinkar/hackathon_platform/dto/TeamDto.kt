// Набор DTO-классов для работы с командами (Team)
//
// CreateTeamRequest — используется при создании новой команды.
// Содержит основные данные: название, описание, максимальное количество участников
// и идентификатор мероприятия (eventId), к которому привязана команда.
//
// TeamResponse — используется для отправки информации о команде клиенту.
// Включает сведения о команде (название, описание, код приглашения, размеры),
// а также информацию о связанном мероприятии.
//
// Метод fromEntity() внутри TeamResponse преобразует сущность Team из базы данных
// в удобный формат TeamResponse для передачи на фронтенд или в API-ответ.


package com.kseniiashinkar.hackathon_platform.dto

// DTO для создания команды
data class CreateTeamRequest(
    val name: String,
    val description: String? = null,
    val maxSize: Int = 5,
    val eventId: Long
)

// DTO для ответа с командой
data class TeamResponse(
    val id: Long,
    val name: String,
    val inviteCode: String,
    val description: String?,
    val maxSize: Int,
    val currentSize: Int,
    val eventId: Long,
    val eventName: String
) {
    companion object {
        fun fromEntity(team: com.kseniiashinkar.hackathon_platform.entity.Team, currentSize: Int = 0): TeamResponse {
            return TeamResponse(
                id = team.id,
                name = team.name,
                inviteCode = team.inviteCode,
                description = team.description,
                maxSize = team.maxSize,
                currentSize = currentSize,
                eventId = team.event.id,
                eventName = team.event.name
            )
        }
    }
}