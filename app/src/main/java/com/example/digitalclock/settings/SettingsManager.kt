package com.example.digitalclock.settings

import android.content.Context
import android.graphics.Color

class SettingsManager(context: Context) {
    private val prefs = context.getSharedPreferences("digital_clock_settings", Context.MODE_PRIVATE)

    fun getColors() = ColorManager.ClockColors(
        time = prefs.getInt(KEY_TIME_COLOR, Color.WHITE),
        date = prefs.getInt(KEY_DATE_COLOR, Color.WHITE),
        battery = prefs.getInt(KEY_BATTERY_COLOR, Color.YELLOW)
    )

    fun setTimeColor(color: Int) {
        prefs.edit().putInt(KEY_TIME_COLOR, color).apply()
    }

    fun setDateColor(color: Int) {
        prefs.edit().putInt(KEY_DATE_COLOR, color).apply()
    }

    fun setBatteryColor(color: Int) {
        prefs.edit().putInt(KEY_BATTERY_COLOR, color).apply()
    }

    fun isKeepScreenOn(): Boolean = prefs.getBoolean(KEY_KEEP_SCREEN, false)

    fun setKeepScreenOn(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_KEEP_SCREEN, enabled).apply()
    }

    companion object {
        private const val KEY_TIME_COLOR = "time_color"
        private const val KEY_DATE_COLOR = "date_color"
        private const val KEY_BATTERY_COLOR = "battery_color"
        private const val KEY_KEEP_SCREEN = "keep_screen"
    }
}
