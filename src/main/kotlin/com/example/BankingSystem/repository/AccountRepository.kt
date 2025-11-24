package com.example.BankingSystem.repository


import com.example.BankingSystem.entity.Account
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong



@Repository
class AccountRepository {
    private val accounts = ConcurrentHashMap<Long, Account>()
    private val idCounter = AtomicLong(1)

    fun save(account: Account): Account {
        if (account.id == null) {
            account.id = idCounter.getAndIncrement()
        }
        accounts[account.id!!] = account
        return account
    }

    fun findById(id: Long): Account? = accounts[id]

    fun findByUserId(userId: Long): List<Account> =
        accounts.values.filter { it.userId == userId }

    fun countByUserId(userId: Long): Long =
        accounts.values.count { it.userId == userId }.toLong()
}