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
import com.example.BankingSystem.entity.Account
import com.example.BankingSystem.service.AccountService






@RestController
@RequestMapping("/api/accounts")
@Tag(name = "Account Management")
class AccountController(
    private val accountService: AccountService
) {
    @PostMapping
    @Operation(summary = "Open account")
    fun openAccount(@RequestParam userId: Long): ResponseEntity<Account> {
        val account = accountService.openAccount(userId)
        return ResponseEntity.status(HttpStatus.CREATED).body(account)
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get account balance")
    fun getAccountBalance(@PathVariable id: Long): ResponseEntity<Account> {
        val account = accountService.getAccountById(id)
        return ResponseEntity.ok(account)
    }
}