package com.skillexchange.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.skillexchange.data.model.SwapOffer

@Dao
interface SwapOfferDao {
    @Query("SELECT * FROM swap_offers WHERE initiatorId = :userId ORDER BY createdAt DESC")
    fun getMyOffers(userId: Int): LiveData<List<SwapOffer>>

    @Query("SELECT * FROM swap_offers WHERE id = :id")
    suspend fun getOfferById(id: Int): SwapOffer?

    @Insert
    suspend fun insertOffer(offer: SwapOffer): Long

    @Update
    suspend fun updateOffer(offer: SwapOffer)
}
