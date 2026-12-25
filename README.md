# Push-up-tracker-1000-a-month-
A 1000 push-ups-per-month tracker. The Android APK is a self-contained offline app built from `android/app/src/main/assets/index.html`.

The GitHub Actions workflow builds `app-debug.apk` for every push to `main`.

Daily targets are randomized for each month, saved on the device, and always add up to exactly 1,000. Shorter months get larger daily targets on average. Log reps with **+1** or **+10**, select a calendar day to review or adjust its total, and watch daily and monthly progress update. Calendar checkboxes show when a day's target is reached.

The Android app schedules a daily 10:30 AM local-time reminder. Allow notifications when prompted; reminders are restored after a device restart.
