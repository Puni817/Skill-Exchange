package com.skillexchange.ui

import android.app.Application
import androidx.lifecycle.*
import com.skillexchange.data.AppDatabase
import com.skillexchange.data.SkillExchangeRepository
import com.skillexchange.data.model.SkillPointLedger
import com.skillexchange.data.model.UserProfile
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = SkillExchangeRepository(AppDatabase.getInstance(application))
    val profile = repo.getProfile()
    val trustScore = repo.getTrustScore(1)
    val balance = repo.getBalance(1)
    val ledger = repo.getLedger(1)

    fun saveProfile(profile: UserProfile) = viewModelScope.launch {
        repo.saveProfile(profile)
    }
    
    fun addLedgerEntry(entry: SkillPointLedger) = viewModelScope.launch {
        repo.addLedgerEntry(entry)
    }
}
