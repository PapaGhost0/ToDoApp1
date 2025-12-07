package com.example.todolist.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.example.todolist.data.Task

object TaskReminderScheduler {

    fun schedule(context: Context, task: Task) {
        val intent = Intent(context, TaskReminderReceiver::class.java)
        intent.putExtra("taskName", task.name)

        val pending = PendingIntent.getBroadcast(
            context,
            task.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarm = context.getSystemService(AlarmManager::class.java)
        alarm.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            task.time,
            pending
        )
    }
}
