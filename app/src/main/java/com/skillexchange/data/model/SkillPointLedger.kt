package com.skillexchange.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "skill_point_ledger")
data class SkillPointLedger(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val description: String,
    val amount: Int,            // positive = credit, negative = debit
    val timestamp: Long = System.currentTimeMillis()
)
