package com.example.BankingSystem.entity

import java.math.BigDecimal
import java.time.LocalDateTime

data class Transaction(
    var id: Long? = null,
    val fromAccountId: Long? = null,  // null for deposits
    val toAccountId: Long? = null,    // null for withdrawals
    val amount: BigDecimal,
    val commission: BigDecimal = BigDecimal.ZERO,
    val type: TransactionType,
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val description: String? = null
)