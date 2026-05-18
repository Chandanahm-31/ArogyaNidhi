package com.arogyasnidhi.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hospitals")
data class HospitalEntity(
    @PrimaryKey val id: String,
    val name: String,
    val address: String,
    val district: String,
    val state: String,
    val latitude: Double,
    val longitude: Double,
    val phoneNumber: String,
    val isGovernment: Boolean,
    val isEmpaneled: Boolean,
    val isEmergency: Boolean,
    val empaneledSchemes: List<String>,
    val rating: Float,
    val bedCount: Int,
)
