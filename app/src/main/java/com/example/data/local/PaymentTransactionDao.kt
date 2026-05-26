package com.example.data.local

import androidx.room.*
import com.example.data.model.PaymentTransaction
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentTransactionDao {
    @Query("SELECT * FROM payment_transactions ORDER BY timestamp DESC")
    fun getAllTransactionsFlow(): Flow<List<PaymentTransaction>>

    @Query("SELECT * FROM payment_transactions ORDER BY timestamp DESC")
    suspend fun getAllTransactionsDirect(): List<PaymentTransaction>

    @Query("SELECT * FROM payment_transactions WHERE userId = :userId ORDER BY timestamp DESC")
    fun getTransactionsForUserFlow(userId: Int): Flow<List<PaymentTransaction>>

    @Query("SELECT * FROM payment_transactions WHERE paymentIntentId = :paymentIntentId LIMIT 1")
    suspend fun getTransactionByIntentId(paymentIntentId: String): PaymentTransaction?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: PaymentTransaction): Long

    @Update
    suspend fun updateTransaction(transaction: PaymentTransaction)

    @Query("DELETE FROM payment_transactions")
    suspend fun clearAllTransactions()
}
