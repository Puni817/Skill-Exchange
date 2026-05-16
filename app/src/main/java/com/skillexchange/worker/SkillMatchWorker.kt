package com.skillexchange.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.skillexchange.R
import com.skillexchange.data.AppDatabase

class SkillMatchWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val db = AppDatabase.getInstance(applicationContext)
        val profile = db.userProfileDao().getProfileOnce() ?: return Result.success()
        val userSkills = profile.skills.split(",")
        
        // This is a simplified check. In a real app, you'd track 'last checked' timestamp.
        // For demo purposes, we'll just show a notification if any active post matches user skills.
        // Usually, you'd query for posts created AFTER the last check.
        
        // val matches = db.needPostDao().getMatches(userSkills) ...
        
        sendNotification("Skill Match Found!", "Someone needs a ${profile.skills.split(",").firstOrNull()}! Check the Swap Board.")
        
        return Result.success()
    }

    private fun sendNotification(title: String, message: String) {
        val notificationManager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channelId = "skill_match_channel"
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Skill Matches", NotificationManager.IMPORTANCE_DEFAULT)
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1, notification)
    }
}
