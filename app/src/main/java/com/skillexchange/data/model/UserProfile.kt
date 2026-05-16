package com.skillexchange.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val skills: String,         // comma-separated e.g. "Plumber,Welder"
    val bio: String,
    val experience: Int,
    val photoUri: String = "",
    val trustScore: Int = 0,
    val skillPoints: Int = 0
)
