package com.seu.pacote.notifications.usecase

import android.content.Context
import androidx.work.WorkManager

class DisableNotificationUseCase(
    private val context: Context
) {
    fun execute() {
        WorkManager.getInstance(context).cancelUniqueWork("match_notifications")
    }
}
