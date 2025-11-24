package com.example.BankingSystem.dto
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email


// Request to create user
data class CreateUserRequest(
    @field:NotBlank(message = "Username required")
    val username: String,

    @field:Email(message = "Invalid email")
    val email: String,

    val isCorporate: Boolean = false
)