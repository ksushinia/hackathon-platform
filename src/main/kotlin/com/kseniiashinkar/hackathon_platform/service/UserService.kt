// Сервис для управления пользователями и их регистрацией
// Получить список всех пользователей
// Найти пользователя по ID
// Сохранить пользователя (создать или обновить)
// Удалить пользователя по ID
// Найти пользователя по email
// Найти пользователей по роли
// Поиск пользователей по имени, фамилии или навыкам
// Обновить роль пользователя
// Аутентификация пользователя по email и паролю
// Зарегистрировать нового пользователя с проверкой данных
// Проверить существование пользователя по email


package com.kseniiashinkar.hackathon_platform.service

import com.kseniiashinkar.hackathon_platform.dto.RegisterUserRequest
import com.kseniiashinkar.hackathon_platform.entity.User
import com.kseniiashinkar.hackathon_platform.entity.UserRole

interface UserService {
    fun findAll(): List<User>
    fun findById(id: Long): User?
    fun save(user: User): User
    fun deleteById(id: Long)
    fun findByEmail(email: String): User?
    fun findByRole(role: UserRole): List<User>
    fun searchUsers(query: String): List<User>
    fun updateUserRole(userId: Long, newRole: UserRole): User
    fun authenticate(email: String, password: String): User?
    fun registerNewUser(request: RegisterUserRequest): User // <-- ДОБАВИТЬ
    fun existsByEmail(email: String): Boolean // <-- ДОБАВИТЬ
}