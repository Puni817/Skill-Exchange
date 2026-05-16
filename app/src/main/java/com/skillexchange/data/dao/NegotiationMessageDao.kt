package com.skillexchange.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.skillexchange.data.model.NegotiationMessage

@Dao
interface NegotiationMessageDao {
    @Query("SELECT * FROM negotiation_messages WHERE swapOfferId = :offerId ORDER BY timestamp ASC")
    fun getMessagesForOffer(offerId: Int): LiveData<List<NegotiationMessage>>

    @Insert
    suspend fun insertMessage(message: NegotiationMessage)
}
