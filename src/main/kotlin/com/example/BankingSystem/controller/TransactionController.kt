package com.example.BankingSystem.controller


// Spring Web annotations
import org.springframework.web.bind.annotation.*
import org.springframework.http.ResponseEntity
import org.springframework.http.HttpStatus
import java.math.BigDecimal
// Validation
import jakarta.validation.Valid

// Swagger/OpenAPI annotations
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag

// Your project classes
import com.example.BankingSystem.dto.DepositRequest
import com.example.BankingSystem.entity.TransactionType
import com.example.BankingSystem.dto.TransactionResponse
import com.example.BankingSystem.dto.WithdrawRequest
import com.example.BankingSystem.dto.TransferRequest
import com.example.BankingSystem.service.TransactionService





@RestController
@RequestMapping("/api/transactions")
@Tag(name = "Transaction Management")
class TransactionController(
    private val transactionService: TransactionService
) {
    @PostMapping("/deposit")
    @Operation(summary = "Deposit money")
    fun deposit(@Valid @RequestBody request: DepositRequest): ResponseEntity<TransactionResponse> {
        val transaction = transactionService.deposit(
            request.accountId,
            request.amount,
            request.description
        )

        val response = TransactionResponse(
            transactionId = transaction.id!!,
            type = transaction.type.name,
            amount = transaction.amount,
            commission = transaction.commission,
            message = "Deposit successful",
            timestamp = transaction.timestamp.toString()
        )

        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @PostMapping("/withdraw")
    @Operation(summary = "Withdraw money")
    fun withdraw(@Valid @RequestBody request: WithdrawRequest): ResponseEntity<TransactionResponse> {
        val transaction = transactionService.withdraw(
            request.accountId,
            request.amount,
            request.description
        )

        val response = TransactionResponse(
            transactionId = transaction.id!!,
            type = transaction.type.name,
            amount = transaction.amount,
            commission = transaction.commission,
            message = "Withdrawal successful",
            timestamp = transaction.timestamp.toString()
        )

        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @PostMapping("/transfer")
    @Operation(summary = "Transfer money (2% commission regular→corporate)")
    fun transfer(@Valid @RequestBody request: TransferRequest): ResponseEntity<TransactionResponse> {
        val transaction = transactionService.transfer(
            request.fromAccountId,
            request.toAccountId,
            request.amount,
            request.description
        )

        // Add commission info to message if applicable
        val message = if (transaction.commission > BigDecimal.ZERO) {
            "Transfer successful (Commission: ${transaction.commission})"
        } else {
            "Transfer successful"
        }

        val response = TransactionResponse(
            transactionId = transaction.id!!,
            type = transaction.type.name,
            amount = transaction.amount,
            commission = transaction.commission,
            message = message,
            timestamp = transaction.timestamp.toString()
        )

        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }
}