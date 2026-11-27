package com.example.digitalclock

import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import com.example.digitalclock.battery.BatteryManager
import com.example.digitalclock.clock.ClockManager
import com.example.digitalclock.clock.DateManager
import com.example.digitalclock.settings.ColorManager
import com.example.digitalclock.settings.SettingsManager
import com.example.digitalclock.ui.ClockView
import com.example.digitalclock.ui.SettingsSidebar

class MainActivity : AppCompatActivity() {

    private lateinit var settingsManager: SettingsManager
    private lateinit var clockView: ClockView
    private lateinit var sidebar: SettingsSidebar
    private lateinit var clockManager: ClockManager
    private lateinit var batteryManager: BatteryManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        enableImmersiveMode()

        settingsManager = SettingsManager(this)
        clockView = ClockView(findViewById(android.R.id.content))
        sidebar = SettingsSidebar(findViewById(android.R.id.content), settingsManager)

        clockManager = ClockManager(
            onTimeChanged = { time -> clockView.setTime(time) },
            onDateChanged = { date -> clockView.setDate(date) }
        )
        batteryManager = BatteryManager(this) { percent ->
            clockView.setBattery(percent)
        }

        clockView.setColors(settingsManager.getColors())
        clockView.setSettingsButtonClick {
            sidebar.toggle()
        }

        sidebar.setOnColorsChanged { colors ->
            clockView.setColors(colors)
        }
        sidebar.setOnKeepScreenChanged { enabled ->
            setKeepScreenOn(enabled)
        }

        setKeepScreenOn(settingsManager.isKeepScreenOn())
        sidebar.refresh()
    }

    override fun onResume() {
        super.onResume()
        clockManager.start()
        batteryManager.start()
        enableImmersiveMode()
    }

    override fun onPause() {
        clockManager.stop()
        batteryManager.stop()
        super.onPause()
    }

    private fun setKeepScreenOn(enabled: Boolean) {
        if (enabled) {
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }

    @Suppress("DEPRECATION")
    private fun enableImmersiveMode() {
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            )
    }
}
