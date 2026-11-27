package com.example.taskflow.task.dashboard


import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.text.SimpleDateFormat
import java.util.*

object AlarmScheduler {
    @SuppressLint("ScheduleExactAlarm")
    fun scheduleTaskAlarm(context: Context, taskId: String, title: String, category: String, deadlineText: String) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        // Exact text match format we used to save our deadline strings
        val sdf = SimpleDateFormat("yyyy-M-d 'at' h:mm a", Locale.getDefault())

        try {
            val date = sdf.parse(deadlineText)
            if (date != null && date.after(Date())) { // Only schedule if time is in the future
                val intent = Intent(context, TaskAlarmReceiver::class.java).apply {
                    putExtra("TASK_ID", taskId)
                    putExtra("TASK_TITLE", title)
                    putExtra("TASK_CATEGORY", category)
                }

                // Unique pending intent registration index matching task ID hash code
                val pendingIntent = PendingIntent.getBroadcast(
                    context,
                    taskId.hashCode(),
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                // Registers the precision hardware schedule request
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    date.time,
                    pendingIntent
                )
            }
        } catch (e: Exception) {
            e.printStackTrace() // Gracefully drops misparsed manual layouts
        }
    }
}
