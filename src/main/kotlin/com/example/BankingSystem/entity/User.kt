package com.example.BankingSystem.entity

data class User(
    var id: Long? = null,
    val username: String,
    val email: String,
    val isCorporate: Boolean = false
)