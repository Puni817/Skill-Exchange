package com.skillexchange.ui

import android.app.Application
import androidx.lifecycle.*
import com.skillexchange.data.AppDatabase
import com.skillexchange.data.SkillExchangeRepository
import com.skillexchange.data.model.SwapOffer
import kotlinx.coroutines.launch

class SwapOfferViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = SkillExchangeRepository(AppDatabase.getInstance(application))
    val myOffers = repo.getMyOffers(1)

    fun submitOffer(offer: SwapOffer) = viewModelScope.launch {
        repo.insertOffer(offer)
    }

    fun acceptOffer(offer: SwapOffer) = viewModelScope.launch {
        repo.updateOffer(offer.copy(status = "ACCEPTED"))
    }

    fun completeSwap(offer: SwapOffer) = viewModelScope.launch {
        repo.completeSwap(offer, userId = 1, partnerId = 0, partnerName = offer.initiatorName)
    }

    fun cancelOffer(offer: SwapOffer) = viewModelScope.launch {
        if (offer.status != "COMPLETED") {
            repo.updateOffer(offer.copy(status = "CANCELLED"))
        }
    }
}
