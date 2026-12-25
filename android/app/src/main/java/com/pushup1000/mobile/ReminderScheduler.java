package com.pushup1000.mobile;

import android.Manifest;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import java.util.Calendar;

final class ReminderScheduler {
    private ReminderScheduler() {}

    static void schedule(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        AlarmManager alarmManager = context.getSystemService(AlarmManager.class);
        Intent intent = new Intent(context, DailyReminderReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                1030,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Calendar nextReminder = Calendar.getInstance();
        nextReminder.set(Calendar.HOUR_OF_DAY, 10);
        nextReminder.set(Calendar.MINUTE, 30);
        nextReminder.set(Calendar.SECOND, 0);
        nextReminder.set(Calendar.MILLISECOND, 0);
        if (!nextReminder.after(Calendar.getInstance())) {
            nextReminder.add(Calendar.DAY_OF_YEAR, 1);
        }

        alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                nextReminder.getTimeInMillis(),
                pendingIntent
        );
    }
}
