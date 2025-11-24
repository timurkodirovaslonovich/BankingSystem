package com.example.BankingSystem.service



import org.springframework.stereotype.Service
import com.example.BankingSystem.repository.UserRepository
import com.example.BankingSystem.entity.User

@Service
class UserService(
    private val userRepository: UserRepository
) {
    fun createUser(username: String, email: String, isCorporate: Boolean): User {
        // Check if username exists
        if (userRepository.existsByUsername(username)) {
            throw IllegalArgumentException("Username '$username' already exists")
        }

        val user = User(username = username, email = email, isCorporate = isCorporate)
        return userRepository.save(user)
    }

    fun getUserById(id: Long): User {
        return userRepository.findById(id)
            ?: throw IllegalArgumentException("User not found with id: $id")
    }

    fun getAllUsers(): List<User> = userRepository.findAll()
}