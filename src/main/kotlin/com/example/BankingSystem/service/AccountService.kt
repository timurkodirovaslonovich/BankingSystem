package com.example.BankingSystem.service



import org.springframework.stereotype.Service
import com.example.BankingSystem.repository.AccountRepository
import com.example.BankingSystem.entity.Account
import java.math.BigDecimal




@Service
class AccountService(
    private val accountRepository: AccountRepository,
    private val userService: UserService
) {
    companion object {
        const val MAX_ACCOUNTS_REGULAR = 5
        const val MAX_ACCOUNTS_CORPORATE = 10
    }

    fun openAccount(userId: Long): Account {
        // Verify user exists
        val user = userService.getUserById(userId)

        // Check account limit
        val accountCount = accountRepository.countByUserId(userId)
        val maxAccounts = if (user.isCorporate) MAX_ACCOUNTS_CORPORATE else MAX_ACCOUNTS_REGULAR

        require(accountCount < maxAccounts) {
            "${if (user.isCorporate) "Corporate" else "Regular"} users can only have $maxAccounts accounts"
        }

        // Create account with 0 balance
        val account = Account(userId = userId)
        return accountRepository.save(account)
    }

    fun getAccountById(id: Long): Account {
        return accountRepository.findById(id)
            ?: throw IllegalArgumentException("Account not found")
    }

    fun updateBalance(accountId: Long, newBalance: BigDecimal) {
        val account = getAccountById(accountId)
        account.balance = newBalance
        accountRepository.save(account)
    }
}