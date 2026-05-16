package com.skillexchange.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.skillexchange.data.model.TrustScoreLog

@Dao
interface TrustScoreLogDao {
    @Query("SELECT COUNT(*) FROM trust_score_log WHERE userId = :userId")
    fun getTrustScore(userId: Int): LiveData<Int>

    @Insert
    suspend fun insertLog(log: TrustScoreLog)
}
