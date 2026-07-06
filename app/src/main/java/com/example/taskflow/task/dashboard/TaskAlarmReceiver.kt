package com.example.taskflow.task.dashboard


import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.taskflow.R

class TaskAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskTitle = intent.getStringExtra("TASK_TITLE") ?: "Task Reminder"
        val taskCategory = intent.getStringExtra("TASK_CATEGORY") ?: "General"

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channelId = "task_reminders_channel"

        // Build notification channel for Android 8.0 (Oreo) and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Task Flow Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Channels system alerts for designated task deadlines"
            }
            notificationManager.createNotificationChannel(channel)
        }

        // Generate the visual alert banner card layout
        // 💡 Find this block inside your TaskAlarmReceiver.kt and change .setSmallIcon():
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.sym_def_app_icon) // 🌟 Change to this safe default icon!
            .setContentTitle(taskTitle)
            .setContentText("Your $taskCategory assignment deadline is here!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()


        // Send out notification dynamically using the unique hashcode of title
        notificationManager.notify(taskTitle.hashCode(), notification)
    }
}
