package com.arogyasnidhi.app.domain.model

data class Hospital(
    val id: String,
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
    val distanceKm: Double = 0.0  // computed from user location
)