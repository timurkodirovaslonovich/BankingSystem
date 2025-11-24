package com.example.BankingSystem.repository


import com.example.BankingSystem.entity.Transaction
import com.example.BankingSystem.entity.TransactionType
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong




@Repository
class TransactionRepository {
    private val transactions = ConcurrentHashMap<Long, Transaction>()
    private val idCounter = AtomicLong(1)

    fun save(transaction: Transaction): Transaction {
        if (transaction.id == null) {
            transaction.id = idCounter.getAndIncrement()
        }
        transactions[transaction.id!!] = transaction
        return transaction
    }

    fun findById(id: Long): Transaction? = transactions[id]

    fun findAll(): List<Transaction> = transactions.values.toList()

    // Find all transactions for a specific account (either sender or receiver)
    fun findByAccountId(accountId: Long): List<Transaction> {
        return transactions.values.filter {
            it.fromAccountId == accountId || it.toAccountId == accountId
        }
    }

    // Find all transactions by type (DEPOSIT, WITHDRAW, TRANSFER)
    fun findByType(type: TransactionType): List<Transaction> {
        return transactions.values.filter { it.type == type }
    }
}