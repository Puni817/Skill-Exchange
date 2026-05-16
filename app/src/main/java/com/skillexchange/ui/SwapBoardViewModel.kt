package com.skillexchange.ui

import android.app.Application
import androidx.lifecycle.*
import com.skillexchange.data.AppDatabase
import com.skillexchange.data.SkillExchangeRepository
import com.skillexchange.data.model.NeedPost
import kotlinx.coroutines.launch

class SwapBoardViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = SkillExchangeRepository(AppDatabase.getInstance(application))
    private val _filter = MutableLiveData<String>("")
    val filter: LiveData<String> = _filter

    val posts: LiveData<List<NeedPost>> = _filter.switchMap { skill ->
        if (skill.isNullOrEmpty() || skill == "All") repo.getAllPosts() else repo.getPostsBySkill(skill)
    }

    fun setFilter(skill: String) {
        _filter.value = skill
    }

    fun insertPost(post: NeedPost) = viewModelScope.launch {
        repo.insertPost(post)
    }
}
