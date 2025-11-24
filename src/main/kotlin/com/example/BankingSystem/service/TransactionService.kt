package com.example.BankingSystem.service






import org.springframework.stereotype.Service
import com.example.BankingSystem.repository.TransactionRepository
import com.example.BankingSystem.entity.Transaction
import com.example.BankingSystem.entity.TransactionType
import java.math.BigDecimal
import java.math.RoundingMode






@Service
class TransactionService(
    private val transactionRepository: TransactionRepository,
    private val accountService: AccountService,
    private val userService: UserService
) {
    companion object {
        val COMMISSION_RATE = BigDecimal("0.02") // 2%
    }

    fun deposit(accountId: Long, amount: BigDecimal, description: String?): Transaction {
        require(amount > BigDecimal.ZERO) { "Amount must be positive" }

        val account = accountService.getAccountById(accountId)
        account.balance = account.balance.add(amount)
        accountService.updateBalance(accountId, account.balance)

        val transaction = Transaction(
            toAccountId = accountId,
            amount = amount,
            type = TransactionType.DEPOSIT,
            description = description ?: "Deposit"
        )

        return transactionRepository.save(transaction)
    }

    fun withdraw(accountId: Long, amount: BigDecimal, description: String?): Transaction {
        require(amount > BigDecimal.ZERO) { "Amount must be positive" }

        val account = accountService.getAccountById(accountId)
        require(account.balance >= amount) { "Insufficient balance" }

        account.balance = account.balance.subtract(amount)
        accountService.updateBalance(accountId, account.balance)

        val transaction = Transaction(
            fromAccountId = accountId,
            amount = amount,
            type = TransactionType.WITHDRAW,
            description = description ?: "Withdrawal"
        )

        return transactionRepository.save(transaction)
    }

    fun transfer(fromAccountId: Long, toAccountId: Long, amount: BigDecimal, description: String?): Transaction {
        require(amount > BigDecimal.ZERO) { "Amount must be positive" }
        require(fromAccountId != toAccountId) { "Cannot transfer to same account" }

        val fromAccount = accountService.getAccountById(fromAccountId)
        val toAccount = accountService.getAccountById(toAccountId)

        val fromUser = userService.getUserById(fromAccount.userId)
        val toUser = userService.getUserById(toAccount.userId)

        // Calculate commission: 2% if regular -> corporate
        val commission = if (!fromUser.isCorporate && toUser.isCorporate) {
            amount.multiply(COMMISSION_RATE).setScale(2, RoundingMode.HALF_UP)
        } else {
            BigDecimal.ZERO
        }

        val totalDeduction = amount.add(commission)
        require(fromAccount.balance >= totalDeduction) { "Insufficient balance" }

        // Update balances
        fromAccount.balance = fromAccount.balance.subtract(totalDeduction)
        toAccount.balance = toAccount.balance.add(amount)

        accountService.updateBalance(fromAccountId, fromAccount.balance)
        accountService.updateBalance(toAccountId, toAccount.balance)

        val transaction = Transaction(
            fromAccountId = fromAccountId,
            toAccountId = toAccountId,
            amount = amount,
            commission = commission,
            type = TransactionType.TRANSFER,
            description = description ?: "Transfer"
        )

        return transactionRepository.save(transaction)
    }
}