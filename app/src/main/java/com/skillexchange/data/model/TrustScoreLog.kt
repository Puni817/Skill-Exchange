package com.skillexchange.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trust_score_log")
data class TrustScoreLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val swapOfferId: Int,
    val partnerId: Int,
    val partnerName: String,
    val userId: Int = 1, // Log for the current user
    val earnedAt: Long = System.currentTimeMillis()
)
