package com.example.data.repository

import com.example.data.local.PaymentTransactionDao
import com.example.data.model.PaymentTransaction
import kotlinx.coroutines.flow.Flow

class PaymentRepository(private val paymentDao: PaymentTransactionDao) {
    val allTransactions: Flow<List<PaymentTransaction>> = paymentDao.getAllTransactionsFlow()

    suspend fun getAllTransactionsDirect(): List<PaymentTransaction> {
        return paymentDao.getAllTransactionsDirect()
    }

    fun getTransactionsForUser(userId: Int): Flow<List<PaymentTransaction>> {
        return paymentDao.getTransactionsForUserFlow(userId)
    }

    suspend fun getTransactionByIntentId(paymentIntentId: String): PaymentTransaction? {
        return paymentDao.getTransactionByIntentId(paymentIntentId)
    }

    suspend fun insertTransaction(transaction: PaymentTransaction): Long {
        return paymentDao.insertTransaction(transaction)
    }

    suspend fun updateTransaction(transaction: PaymentTransaction) {
        paymentDao.updateTransaction(transaction)
    }

    suspend fun clearAllTransactions() {
        paymentDao.clearAllTransactions()
    }
}
