package com.skillexchange.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.skillexchange.data.dao.*
import com.skillexchange.data.model.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [UserProfile::class, NeedPost::class, SwapOffer::class,
                NegotiationMessage::class, TrustScoreLog::class, SkillPointLedger::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userProfileDao(): UserProfileDao
    abstract fun needPostDao(): NeedPostDao
    abstract fun swapOfferDao(): SwapOfferDao
    abstract fun negotiationMessageDao(): NegotiationMessageDao
    abstract fun trustScoreLogDao(): TrustScoreLogDao
    abstract fun skillPointLedgerDao(): SkillPointLedgerDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "skillexchange_db")
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Seed data
                            CoroutineScope(Dispatchers.IO).launch {
                                val database = getInstance(context)
                                database.userProfileDao().saveProfile(
                                    UserProfile(
                                        id = 1,
                                        name = "Ravi Kumar",
                                        skills = "Plumber",
                                        bio = "Experienced plumber with 10 years of experience in rural plumbing systems.",
                                        experience = 10,
                                        trustScore = 0,
                                        skillPoints = 100
                                    )
                                )
                                // Sample posts
                                database.needPostDao().insertPost(NeedPost(skillRequired = "Electrician", description = "Wiring fix for water pump", durationHours = 2, urgency = "Today", authorName = "Suresh", authorId = 2))
                                database.needPostDao().insertPost(NeedPost(skillRequired = "Welder", description = "Gate repair", durationHours = 4, urgency = "This Week", authorName = "Amit", authorId = 3))
                                database.needPostDao().insertPost(NeedPost(skillRequired = "Carpenter", description = "Roof structural repair", durationHours = 8, urgency = "Flexible", authorName = "Lakhan", authorId = 4))
                                database.needPostDao().insertPost(NeedPost(skillRequired = "Mobile Repair", description = "Screen replacement", durationHours = 1, urgency = "Today", authorName = "Priya", authorId = 5))
                                database.needPostDao().insertPost(NeedPost(skillRequired = "Plumber", description = "Kitchen pipe leak", durationHours = 2, urgency = "Flexible", authorName = "Vikram", authorId = 6))
                            }
                        }
                    })
                    .build().also { INSTANCE = it }
            }
        }
    }
}
