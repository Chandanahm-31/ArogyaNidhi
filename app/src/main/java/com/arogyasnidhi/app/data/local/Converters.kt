package com.arogyasnidhi.app.data.local

import androidx.room.TypeConverter

object Converters {
    @TypeConverter
    fun fromList(list: List<String>?): String {
        return list?.joinToString(",") ?: ""
    }

    @TypeConverter
    fun toList(str: String?): List<String> {
        return if (str.isNullOrBlank()) {
            emptyList()
        } else {
            str.split(",")
        }
    }
}
