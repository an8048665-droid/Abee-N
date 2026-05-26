package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val email: String,
    val passwordHash: String,
    val planType: String = "Free", // "Free" or "Pro Plan"
    val isPremium: Boolean = false,
    val subscriptionExpiry: Long = 0L, // timestamp
    val credits: Int = 50,
    val registrationDate: Long = System.currentTimeMillis()
)
