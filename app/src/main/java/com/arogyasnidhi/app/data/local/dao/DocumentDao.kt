package com.arogyasnidhi.app.data.local.dao

import androidx.room.*
import com.arogyasnidhi.app.data.local.entities.DocumentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DocumentDao {
    @Query("SELECT * FROM documents WHERE schemeId = :schemeId")
    fun getDocumentsForScheme(schemeId: String): Flow<List<DocumentEntity>>

    @Query("SELECT * FROM documents")
    fun getAllDocuments(): Flow<List<DocumentEntity>>

    @Update
    suspend fun updateDocument(document: DocumentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDocuments(docs: List<DocumentEntity>)

    @Query("SELECT COUNT(*) FROM documents WHERE schemeId = :schemeId AND isUploaded = 1")
    fun getUploadedCount(schemeId: String): Flow<Int>
}
