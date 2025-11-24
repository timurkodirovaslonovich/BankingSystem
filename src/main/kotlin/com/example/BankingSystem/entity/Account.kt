package com.example.BankingSystem.entity

import java.math.BigDecimal

data class Account (
    var id: Long? = null,
    val userId: Long,
    var balance: BigDecimal = BigDecimal.ZERO
)