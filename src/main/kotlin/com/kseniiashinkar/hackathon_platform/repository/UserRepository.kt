// Репозиторий UserRepository управляет сущностью User и предоставляет стандартные CRUD операции через JpaRepository.
// Включены методы для поиска и проверки пользователей по различным критериям:
// 1. findByEmail — получить пользователя по email, возвращает Optional для безопасной обработки отсутствия.
// 2. existsByEmail — проверить, зарегистрирован ли пользователь с данным email.
// 3. findByRole — получить всех пользователей с конкретной ролью (например, участники, менторы).
// 4. findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase — поиск пользователей по имени или фамилии без учета регистра.
// 5. findBySkillsContainingIgnoreCase — поиск пользователей по навыкам с частичным совпадением текста, игнорируя регистр.


package com.kseniiashinkar.hackathon_platform.repository

import com.kseniiashinkar.hackathon_platform.entity.User
import com.kseniiashinkar.hackathon_platform.entity.UserRole
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface UserRepository : JpaRepository<User, Long> {

    // Найти пользователя по email
    fun findByEmail(email: String): Optional<User>

    // Проверить существует ли пользователь с таким email
    fun existsByEmail(email: String): Boolean

    // Найти пользователей по роли
    fun findByRole(role: UserRole): List<User>

    // Найти пользователей по имени или фамилии
    fun findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
        firstName: String,
        lastName: String
    ): List<User>

    // Найти пользователей по навыкам
    fun findBySkillsContainingIgnoreCase(skills: String): List<User>
}