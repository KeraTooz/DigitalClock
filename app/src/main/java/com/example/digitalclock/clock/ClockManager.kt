package com.example.digitalclock.clock

import android.os.Handler
import android.os.Looper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ClockManager(
    private val onTimeChanged: (String) -> Unit,
    private val onDateChanged: (String) -> Unit
) {
    private val handler = Handler(Looper.getMainLooper())
    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    private val tick = object : Runnable {
        override fun run() {
            val now = Date()
            onTimeChanged(timeFormat.format(now))
            onDateChanged(DateManager.format(now))
            handler.postDelayed(this, 250L)
        }
    }

    fun start() {
        handler.removeCallbacks(tick)
        tick.run()
    }

    fun stop() {
        handler.removeCallbacks(tick)
    }
}
