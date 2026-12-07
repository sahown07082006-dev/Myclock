package com.rafi.niribili.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object TimeUtils {
    const val SECOND = 1000L
    const val MINUTE = 60 * SECOND
    const val HOUR = 60 * MINUTE
    const val DAY = 24 * HOUR

    fun elapsed(startMs: Long, nowMs: Long = System.currentTimeMillis()): Long {
        val d = nowMs - startMs
        return if (d < 0) 0L else d
    }

    data class Parts(val days: Long, val hours: Long, val minutes: Long, val seconds: Long)

    fun parts(millis: Long): Parts {
        val safe = if (millis < 0) 0L else millis
        val days = safe / DAY
        val hours = (safe % DAY) / HOUR
        val minutes = (safe % HOUR) / MINUTE
        val seconds = (safe % MINUTE) / SECOND
        return Parts(days, hours, minutes, seconds)
    }

    fun formatDuration(millis: Long): String {
        val p = parts(millis)
        return buildString {
            if (p.days > 0) append(BengaliDigits.convert(p.days), " দিন ")
            if (p.hours > 0 || p.days > 0) append(BengaliDigits.convert(p.hours), " ঘণ্টা ")
            if (p.minutes > 0 || p.hours > 0 || p.days > 0) append(BengaliDigits.convert(p.minutes), " মিনিট ")
            append(BengaliDigits.convert(p.seconds), " সেকেন্ড")
        }.trim()
    }

    fun formatShort(millis: Long): String {
        val p = parts(millis)
        return if (p.days > 0) "${BengaliDigits.convert(p.days)}দ ${BengaliDigits.convert(p.hours)}ঘ"
        else if (p.hours > 0) "${BengaliDigits.convert(p.hours)}ঘ ${BengaliDigits.convert(p.minutes)}ম"
        else if (p.minutes > 0) "${BengaliDigits.convert(p.minutes)}ম ${BengaliDigits.convert(p.seconds)}স"
        else "${BengaliDigits.convert(p.seconds)}স"
    }

    fun formatDate(ms: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        return sdf.format(Date(ms))
    }

    fun dayNumber(ms: Long): Int = (ms / DAY).toInt()

    fun milestoneMillis(): List<Long> = listOf(
        1 * HOUR, 6 * HOUR, 1 * DAY, 3 * DAY, 7 * DAY, 15 * DAY, 30 * DAY, 100 * DAY
    )

    fun nextMilestone(millis: Long): Long {
        for (m in milestoneMillis()) if (millis < m) return m
        return milestoneMillis().last()
    }
}