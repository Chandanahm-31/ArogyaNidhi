package com.arogyasnidhi.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "documents")
data class DocumentEntity(
    @PrimaryKey val id: String,
    val name: String,
    val nameKannada: String,
    val description: String,
    val schemeId: String,
    val isRequired: Boolean,
    val isUploaded: Boolean,
    val localFilePath: String?,
    val uploadedAt: Long?,
)
