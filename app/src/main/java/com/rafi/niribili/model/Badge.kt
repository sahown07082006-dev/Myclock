package com.rafi.niribili.model

import com.rafi.niribili.util.TimeUtils

data class Badge(
    val id: String,
    val nameRes: Int,
    val requirementMillis: Long,
    val description: String
)

object Badges {
    val all = listOf(
        Badge("1h", com.rafi.niribili.R.string.badge_1h, TimeUtils.HOUR, "১ ঘণ্টা দূরে থাকুন"),
        Badge("6h", com.rafi.niribili.R.string.badge_6h, 6 * TimeUtils.HOUR, "৬ ঘণ্টা দূরে থাকুন"),
        Badge("1d", com.rafi.niribili.R.string.badge_1d, TimeUtils.DAY, "১ দিন দূরে থাকুন"),
        Badge("3d", com.rafi.niribili.R.string.badge_3d, 3 * TimeUtils.DAY, "৩ দিন দূরে থাকুন"),
        Badge("7d", com.rafi.niribili.R.string.badge_7d, 7 * TimeUtils.DAY, "৭ দিন দূরে থাকুন"),
        Badge("15d", com.rafi.niribili.R.string.badge_15d, 15 * TimeUtils.DAY, "১৫ দিন দূরে থাকুন"),
        Badge("30d", com.rafi.niribili.R.string.badge_30d, 30 * TimeUtils.DAY, "৩০ দিন দূরে থাকুন"),
        Badge("100d", com.rafi.niribili.R.string.badge_100d, 100 * TimeUtils.DAY, "১০০ দিন দূরে থাকুন")
    )
}