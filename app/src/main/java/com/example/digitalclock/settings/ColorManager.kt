package com.example.digitalclock.settings

import android.graphics.Color

object ColorManager {
    data class ClockColors(
        val time: Int,
        val date: Int,
        val battery: Int
    )

    data class ColorOption(val label: String, val value: Int)

    val options = listOf(
        ColorOption("Merah", Color.rgb(244, 67, 54)),
        ColorOption("Kuning", Color.rgb(255, 235, 59)),
        ColorOption("Hijau", Color.rgb(76, 220, 110)),
        ColorOption("Biru", Color.rgb(66, 165, 245)),
        ColorOption("Putih", Color.WHITE)
    )

    fun colorForName(name: String): Int =
        options.firstOrNull { it.label == name }?.value ?: Color.WHITE
}
