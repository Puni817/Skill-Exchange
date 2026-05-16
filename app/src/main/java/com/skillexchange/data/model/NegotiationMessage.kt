package com.skillexchange.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "negotiation_messages")
data class NegotiationMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val swapOfferId: Int,
    val senderId: Int,
    val senderName: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)
