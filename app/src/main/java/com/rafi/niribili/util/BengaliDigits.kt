package com.rafi.niribili.util

object BengaliDigits {
    private val map = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
    fun convert(input: String): String = buildString {
        for (c in input) {
            if (c in '0'..'9') append(map[c - '0']) else append(c)
        }
    }
    fun convert(n: Long): String = convert(n.toString())
    fun convert(n: Int): String = convert(n.toString())
}