package com.skillexchange

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.skillexchange.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navController = findNavController(R.id.nav_host_fragment)
        val navView: BottomNavigationView = binding.bottomNav
        navView.setupWithNavController(navController)

        scheduleWork()
    }

    private fun scheduleWork() {
        val request = androidx.work.PeriodicWorkRequestBuilder<com.skillexchange.worker.SkillMatchWorker>(1, java.util.concurrent.TimeUnit.HOURS).build()
        androidx.work.WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "skill_match",
            androidx.work.ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }
}
