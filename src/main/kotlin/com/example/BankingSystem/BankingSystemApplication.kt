package com.example.BankingSystem

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BankingSystemApplication

fun main(args: Array<String>) {
	runApplication<BankingSystemApplication>(*args)
    println("Banking system started")
    println("swagger: http://localhost:8080/swagger-ui.html")
}
