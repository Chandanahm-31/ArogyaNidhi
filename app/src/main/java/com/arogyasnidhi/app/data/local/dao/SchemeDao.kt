package com.arogyasnidhi.app.data.local.dao

import androidx.room.*
import com.arogyasnidhi.app.data.local.entities.SchemeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SchemeDao {
    @Query("SELECT * FROM schemes WHERE isActive = 1")
    fun getAllSchemes(): Flow<List<SchemeEntity>>

    @Query("SELECT * FROM schemes WHERE id = :id")
    suspend fun getSchemeById(id: String): SchemeEntity?

    @Query("SELECT * FROM schemes WHERE id IN (:ids)")
    fun getSchemesByIds(ids: List<String>): Flow<List<SchemeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchemes(schemes: List<SchemeEntity>)

    @Query("DELETE FROM schemes")
    suspend fun clearAll()
}
