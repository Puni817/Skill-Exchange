package com.skillexchange.ui

import android.app.Application
import androidx.lifecycle.*
import com.skillexchange.data.AppDatabase
import com.skillexchange.data.SkillExchangeRepository
import com.skillexchange.data.model.NegotiationMessage
import kotlinx.coroutines.launch

class NegotiationViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = SkillExchangeRepository(AppDatabase.getInstance(application))
    private val _offerId = MutableLiveData<Int>()
    
    val messages: LiveData<List<NegotiationMessage>> = _offerId.switchMap { id ->
        repo.getMessages(id)
    }

    fun init(id: Int) {
        _offerId.value = id
    }

    fun sendMessage(text: String, senderName: String) = viewModelScope.launch {
        val id = _offerId.value ?: return@launch
        repo.sendMessage(
            NegotiationMessage(
                swapOfferId = id,
                senderId = 1,
                senderName = senderName,
                text = text
            )
        )
    }
}
