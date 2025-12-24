package com.seu.pacote.notifications.usecase

import android.content.Context
import androidx.work.*
import com.seu.pacote.notifications.work.MatchNotificationWorker
import java.util.concurrent.TimeUnit

class EnableNotificationUseCase(
    private val context: Context
) {
    fun execute(intervalMinutes: Long = 60) {
        val request = PeriodicWorkRequestBuilder<MatchNotificationWorker>(intervalMinutes, TimeUnit.MINUTES)
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build()
            )
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "match_notifications",
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }
}
