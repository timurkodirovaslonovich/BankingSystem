package com.example.BankingSystem.dto

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal


data class DepositRequest(
    @field:NotNull val accountId: Long,
    @field:DecimalMin("0.01") val amount: BigDecimal,
    val description: String? = null
)

data class WithdrawRequest(
    @field:NotNull val accountId: Long,
    @field:DecimalMin("0.01") val amount: BigDecimal,
    val description: String? = null
)

data class TransferRequest(
    @field:NotNull val fromAccountId: Long,
    @field:NotNull val toAccountId: Long,
    @field:DecimalMin("0.01") val amount: BigDecimal,
    val description: String? = null
)

data class TransactionResponse(
    val transactionId: Long,
    val type: String,
    val amount: BigDecimal,
    val commission: BigDecimal,
    val message: String,
    val timestamp: String
)