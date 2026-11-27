package com.example.digitalclock.battery

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager as AndroidBatteryManager

class BatteryManager(
    private val context: Context,
    private val onBatteryChanged: (Int) -> Unit
) {
    private var isRegistered = false

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            intent ?: return
            val level = intent.getIntExtra(AndroidBatteryManager.EXTRA_LEVEL, -1)
            val scale = intent.getIntExtra(AndroidBatteryManager.EXTRA_SCALE, 100)
            if (level >= 0 && scale > 0) {
                onBatteryChanged((level * 100) / scale)
            }
        }
    }

    fun start() {
        val filter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        val stickyIntent = context.registerReceiver(receiver, filter)
        stickyIntent?.let { receiver.onReceive(context, it) }
        isRegistered = true
    }

    fun stop() {
        if (isRegistered) {
            try {
                context.unregisterReceiver(receiver)
            } catch (_: IllegalArgumentException) {
                // Receiver sudah tidak terdaftar.
            }
            isRegistered = false
        }
    }
}
