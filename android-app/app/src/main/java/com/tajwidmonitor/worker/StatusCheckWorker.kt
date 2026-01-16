package com.tajwidmonitor.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.ListenableWorker.Result
import androidx.work.WorkerParameters
import com.tajwidmonitor.R
import com.tajwidmonitor.data.model.UserStatus
import com.tajwidmonitor.data.repository.AuthRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

@HiltWorker
class StatusCheckWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val authRepository: AuthRepository
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            // Check if user is logged in
            val isLoggedIn = authRepository.isLoggedIn().first()
            if (!isLoggedIn) return Result.failure()

            // Fetch latest user data from API
            val result = authRepository.getCurrentUser()
            result.getOrNull()?.let { user ->
                if (user.status == UserStatus.ACTIVE) {
                    showNotification()
                    // If active, we might want to cancel future work, but periodic work is hard to cancel from within.
                    // Ideally the app cancels it upon login/home navigation.
                    return Result.success()
                }
            }
            Result.retry() 
        } catch (e: Exception) {
            Result.retry()
        }
    }

    private fun showNotification() {
        val channelId = "account_status"
        val notificationId = 1

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Account Status"
            val descriptionText = "Notifications for account activation status"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(channelId, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground) 
            .setContentTitle("Akun Diaktifkan")
            .setContentText("Akun Anda telah disetujui oleh Admin. Silakan login.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        if (ActivityCompat.checkSelfPermission(
                applicationContext,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            NotificationManagerCompat.from(applicationContext).notify(notificationId, builder.build())
        }
    }
}
