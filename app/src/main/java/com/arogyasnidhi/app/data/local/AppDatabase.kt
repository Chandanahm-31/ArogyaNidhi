package com.arogyasnidhi.app.data.local

import androidx.room.*
import com.arogyasnidhi.app.data.local.dao.*
import com.arogyasnidhi.app.data.local.entities.*

@Database(
    entities = [
        SchemeEntity::class,
        HospitalEntity::class,
        DocumentEntity::class,
        ChatMessageEntity::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun schemeDao(): SchemeDao
    abstract fun hospitalDao(): HospitalDao
    abstract fun documentDao(): DocumentDao
    abstract fun chatDao(): ChatMessageDao
}
