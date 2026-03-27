package com.yourname.socialdistance

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import java.util.Calendar

class ZenBlockerService : AccessibilityService() {

    private val blockedApps = listOf(
        "com.google.android.youtube",
        "com.instagram.android",
        "com.facebook.katana"
    )

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            
            val packageName = event.packageName?.toString()

            if (blockedApps.contains(packageName) && isWorkingHours()) {
                val blockIntent = Intent(this, BlockActivity::class.java)
                blockIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                startActivity(blockIntent)
            }
        }
    }

    private fun isWorkingHours(): Boolean {
        val calendar = Calendar.getInstance()
        val currentHour = calendar.get(Calendar.HOUR_OF_DAY) 
        val currentDay = calendar.get(Calendar.DAY_OF_WEEK)

        // Weekend bypass
        if (currentDay == Calendar.SATURDAY || currentDay == Calendar.SUNDAY) {
            return false 
        }

        // Block between 9:00 AM (9) and 4:59 PM (16)
        return currentHour in 9..16
    }

    override fun onInterrupt() {}
}