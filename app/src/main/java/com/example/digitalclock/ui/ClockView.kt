package com.example.digitalclock.ui

import android.graphics.Color
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import com.example.digitalclock.R
import com.example.digitalclock.settings.ColorManager

class ClockView(root: View) {
    private val timeText: TextView = root.findViewById(R.id.textTime)
    private val dateText: TextView = root.findViewById(R.id.textDate)
    private val batteryText: TextView = root.findViewById(R.id.textBattery)
    private val settingsButton: ImageButton = root.findViewById(R.id.buttonSettings)

    fun setTime(value: String) {
        timeText.text = value
    }

    fun setDate(value: String) {
        dateText.text = value
    }

    fun setBattery(percent: Int) {
        batteryText.text = "$percent%"
    }

    fun setColors(colors: ColorManager.ClockColors) {
        timeText.setTextColor(colors.time)
        dateText.setTextColor(colors.date)
        batteryText.setTextColor(colors.battery)
    }

    fun setSettingsButtonClick(action: () -> Unit) {
        settingsButton.setOnClickListener { action() }
    }
}
