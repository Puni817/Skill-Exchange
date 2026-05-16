package com.skillexchange.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "swap_offers")
data class SwapOffer(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val needPostId: Int,
    val initiatorId: Int,
    val initiatorName: String,
    val skillOffered: String,
    val hoursOffered: Int,
    val message: String,
    val status: String = "PENDING",   // PENDING, ACCEPTED, COMPLETED, CANCELLED
    val myConfirmed: Boolean = false,
    val theirConfirmed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
