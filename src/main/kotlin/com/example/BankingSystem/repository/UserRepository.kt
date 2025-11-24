package com.example.BankingSystem.repository
import com.example.BankingSystem.entity.User


import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong



@Repository
class UserRepository {
    private val users = ConcurrentHashMap<Long, User>()
    private val idCounter = AtomicLong(1)

    fun save(user: User): User {
        if (user.id == null) {
            user.id = idCounter.getAndIncrement()
        }
        users[user.id!!] = user
        return user
    }

    fun findById(id: Long): User? = users[id]

    fun findAll(): List<User> = users.values.toList()

    fun existsByUsername(username: String): Boolean =
        users.values.any { it.username == username }
}