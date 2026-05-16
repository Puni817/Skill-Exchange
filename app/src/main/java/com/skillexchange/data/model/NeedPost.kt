package com.skillexchange.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "need_posts")
data class NeedPost(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val skillRequired: String,
    val description: String,
    val durationHours: Int,
    val urgency: String,        // "Today", "This Week", "Flexible"
    val authorName: String,
    val authorId: Int,
    val createdAt: Long = System.currentTimeMillis(),
    val expiresAt: Long = System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L,
    val isActive: Boolean = true
)
