package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "payment_transactions")
data class PaymentTransaction(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val email: String,
    val gateway: String, // "Stripe", "JazzCash", "Easypaisa"
    val amount: Double,
    val status: String, // "Pending", "Completed", "Failed"
    val timestamp: Long = System.currentTimeMillis(),
    val paymentIntentId: String,
    val webhookVerified: Boolean = false,
    val verificationSignature: String = ""
)
