package com.example.campus360.util

import android.app.Activity
import android.content.Intent

fun restartApp(activity: Activity) {
    val intent = activity.packageManager
        .getLaunchIntentForPackage(activity.packageName)

    intent?.addFlags(
        Intent.FLAG_ACTIVITY_CLEAR_TOP or
                Intent.FLAG_ACTIVITY_NEW_TASK
    )

    activity.startActivity(intent)
    activity.finish()
}
