package com.example.digitalclock.clock

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateManager {
    private val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id", "ID"))

    fun format(date: Date = Date()): String {
        return dateFormat.format(date).replaceFirst("Jumat", "Jum'at")
    }
}
