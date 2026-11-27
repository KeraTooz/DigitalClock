package com.example.digitalclock.ui

import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import com.example.digitalclock.R
import com.example.digitalclock.settings.ColorManager
import com.example.digitalclock.settings.SettingsManager

class SettingsSidebar(
    root: View,
    private val settings: SettingsManager
) {
    private val panel: View = root.findViewById(R.id.settingsSidebar)
    private val closeButton: View = root.findViewById(R.id.buttonCloseSidebar)
    private val keepScreenSwitch: Switch = root.findViewById(R.id.switchKeepScreen)

    private var colorsChanged: ((ColorManager.ClockColors) -> Unit)? = null
    private var keepScreenChanged: ((Boolean) -> Unit)? = null

    init {
        closeButton.setOnClickListener { hide() }
        keepScreenSwitch.setOnCheckedChangeListener { _, checked ->
            settings.setKeepScreenOn(checked)
            keepScreenChanged?.invoke(checked)
        }
        bindColorButtons(R.id.timeColorOptions, ::selectTimeColor)
        bindColorButtons(R.id.dateColorOptions, ::selectDateColor)
        bindColorButtons(R.id.batteryColorOptions, ::selectBatteryColor)
        refresh()
    }

    fun setOnColorsChanged(listener: (ColorManager.ClockColors) -> Unit) {
        colorsChanged = listener
    }

    fun setOnKeepScreenChanged(listener: (Boolean) -> Unit) {
        keepScreenChanged = listener
    }

    fun toggle() {
        if (panel.visibility == View.VISIBLE) hide() else show()
    }

    private fun show() {
        refresh()
        panel.visibility = View.VISIBLE
    }

    private fun hide() {
        panel.visibility = View.GONE
    }

    fun refresh() {
        keepScreenSwitch.isChecked = settings.isKeepScreenOn()
    }

    private fun bindColorButtons(containerId: Int, onColorSelected: (Int) -> Unit) {
        val container = panel.findViewById<LinearLayout>(containerId)
        for (index in 0 until container.childCount) {
            val button = container.getChildAt(index) as? Button ?: continue
            val color = ColorManager.options[index].value
            button.setBackgroundColor(color)
            button.contentDescription = ColorManager.options[index].label
            button.setOnClickListener { onColorSelected(color) }
        }
    }

    private fun selectTimeColor(color: Int) {
        settings.setTimeColor(color)
        publishColors()
    }

    private fun selectDateColor(color: Int) {
        settings.setDateColor(color)
        publishColors()
    }

    private fun selectBatteryColor(color: Int) {
        settings.setBatteryColor(color)
        publishColors()
    }

    private fun publishColors() {
        colorsChanged?.invoke(settings.getColors())
    }
}
