package com.skillexchange.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.skillexchange.data.model.SkillPointLedger

@Dao
interface SkillPointLedgerDao {
    @Query("SELECT * FROM skill_point_ledger WHERE userId = :userId ORDER BY timestamp DESC")
    fun getLedger(userId: Int): LiveData<List<SkillPointLedger>>

    @Query("SELECT COALESCE(SUM(amount), 0) FROM skill_point_ledger WHERE userId = :userId")
    fun getBalance(userId: Int): LiveData<Int>

    @Insert
    suspend fun insertEntry(entry: SkillPointLedger)
}
