package com.skillexchange.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.skillexchange.data.model.NeedPost

@Dao
interface NeedPostDao {
    @Query("SELECT * FROM need_posts WHERE isActive = 1 ORDER BY CASE urgency WHEN 'Today' THEN 0 WHEN 'This Week' THEN 1 ELSE 2 END, createdAt DESC")
    fun getAllActivePosts(): LiveData<List<NeedPost>>

    @Query("SELECT * FROM need_posts WHERE isActive = 1 AND skillRequired = :skill ORDER BY createdAt DESC")
    fun getPostsBySkill(skill: String): LiveData<List<NeedPost>>

    @Insert
    suspend fun insertPost(post: NeedPost)

    @Query("UPDATE need_posts SET isActive = 0 WHERE id = :id")
    suspend fun deactivatePost(id: Int)
}
