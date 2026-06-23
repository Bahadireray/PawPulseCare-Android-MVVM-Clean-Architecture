package com.example.pawpulsecare.core.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PawPulseReminderScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun scheduleLocalReminder(title: String, body: String, delayMinutes: Long) {
        val data = Data.Builder().putString(KEY_TITLE, title).putString(KEY_BODY, body).build()
        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInputData(data)
            .setInitialDelay(delayMinutes, TimeUnit.MINUTES)
            .build()
        WorkManager.getInstance(context).enqueue(request)
    }

    companion object {
        const val CHANNEL_ID = "pawpulse_reminders"
        const val KEY_TITLE = "title"
        const val KEY_BODY = "body"
    }
}

class ReminderWorker(
    private val appContext: Context,
    workerParameters: WorkerParameters
) : CoroutineWorker(appContext, workerParameters) {
    override suspend fun doWork(): Result {
        val manager =
            appContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(
                    PawPulseReminderScheduler.CHANNEL_ID,
                    appContext.getString(com.example.pawpulsecare.R.string.notification_channel_reminders),
                    NotificationManager.IMPORTANCE_DEFAULT
                )
            )
        }
        if (ContextCompat.checkSelfPermission(
                appContext,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return Result.success()
        }
        val title = inputData.getString(PawPulseReminderScheduler.KEY_TITLE).orEmpty()
        val body = inputData.getString(PawPulseReminderScheduler.KEY_BODY).orEmpty()
        val notification =
            NotificationCompat.Builder(appContext, PawPulseReminderScheduler.CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title)
                .setContentText(body)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .build()
        NotificationManagerCompat.from(appContext).notify(title.hashCode(), notification)
        return Result.success()
    }
}
