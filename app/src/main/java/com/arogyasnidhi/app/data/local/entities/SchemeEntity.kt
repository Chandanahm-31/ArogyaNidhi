package com.arogyasnidhi.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "schemes")
data class SchemeEntity(
    @PrimaryKey val id: String,
    val name: String,
    val nameKannada: String,
    val description: String,
    val descriptionKannada: String,
    val maxCoverageAmount: Double,
    val eligibilityCriteria: List<String>,
    val requiredDocuments: List<String>,
    val targetGroups: List<String>,
    val ministry: String,
    val applicationUrl: String,
    val isActive: Boolean,
    val lastUpdated: Long,
)
