package com.skillexchange.data

import androidx.room.Transaction
import com.skillexchange.data.model.*

class SkillExchangeRepository(private val db: AppDatabase) {

    // Profile
    fun getProfile() = db.userProfileDao().getProfile()
    suspend fun saveProfile(profile: UserProfile) = db.userProfileDao().saveProfile(profile)
    suspend fun getProfileOnce() = db.userProfileDao().getProfileOnce()

    // Need Posts
    fun getAllPosts() = db.needPostDao().getAllActivePosts()
    fun getPostsBySkill(skill: String) = db.needPostDao().getPostsBySkill(skill)
    suspend fun insertPost(post: NeedPost) = db.needPostDao().insertPost(post)

    // Swap Offers
    fun getMyOffers(userId: Int) = db.swapOfferDao().getMyOffers(userId)
    suspend fun insertOffer(offer: SwapOffer) = db.swapOfferDao().insertOffer(offer)
    suspend fun updateOffer(offer: SwapOffer) = db.swapOfferDao().updateOffer(offer)
    suspend fun getOfferById(id: Int) = db.swapOfferDao().getOfferById(id)

    // Negotiation
    fun getMessages(offerId: Int) = db.negotiationMessageDao().getMessagesForOffer(offerId)
    suspend fun sendMessage(msg: NegotiationMessage) = db.negotiationMessageDao().insertMessage(msg)

    // Trust Score
    fun getTrustScore(userId: Int) = db.trustScoreLogDao().getTrustScore(userId)
    suspend fun addTrustLog(log: TrustScoreLog) = db.trustScoreLogDao().insertLog(log)

    // Skill Points
    fun getLedger(userId: Int) = db.skillPointLedgerDao().getLedger(userId)
    fun getBalance(userId: Int) = db.skillPointLedgerDao().getBalance(userId)
    suspend fun addLedgerEntry(entry: SkillPointLedger) = db.skillPointLedgerDao().insertEntry(entry)

    // Atomic swap completion — both confirmations + trust score increment in one transaction
    @Transaction
    suspend fun completeSwap(offer: SwapOffer, userId: Int, partnerId: Int, partnerName: String) {
        val updated = offer.copy(status = "COMPLETED", myConfirmed = true, theirConfirmed = true)
        db.swapOfferDao().updateOffer(updated)
        db.trustScoreLogDao().insertLog(TrustScoreLog(swapOfferId = offer.id, partnerId = partnerId, partnerName = partnerName, userId = userId))
        db.skillPointLedgerDao().insertEntry(SkillPointLedger(userId = userId, description = "Completed swap with $partnerName", amount = offer.hoursOffered))
    }
}
