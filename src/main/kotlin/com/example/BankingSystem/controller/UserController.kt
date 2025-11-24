package com.example.BankingSystem.controller


// Spring Web annotations
import org.springframework.web.bind.annotation.*
import org.springframework.http.ResponseEntity
import org.springframework.http.HttpStatus

// Validation
import jakarta.validation.Valid

// Swagger/OpenAPI annotations
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag

// Your project classes
import com.example.BankingSystem.dto.CreateUserRequest
import com.example.BankingSystem.entity.User
import com.example.BankingSystem.service.UserService


@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management")
class UserController(
    private val userService: UserService
) {
    @PostMapping
    @Operation(summary = "Create user")
    fun createUser(@Valid @RequestBody request: CreateUserRequest): ResponseEntity<User> {
        val user = userService.createUser(request.username, request.email, request.isCorporate)
        return ResponseEntity.status(HttpStatus.CREATED).body(user)
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID")
    fun getUserById(@PathVariable id: Long): ResponseEntity<User> {
        val user = userService.getUserById(id)
        return ResponseEntity.ok(user)
    }

    @GetMapping
    @Operation(summary = "Get all users")
    fun getAllUsers(): ResponseEntity<List<User>> {
        val users = userService.getAllUsers()
        return ResponseEntity.ok(users)
    }
}