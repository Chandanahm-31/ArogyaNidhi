package com.arogyasnidhi.app.domain.model

data class Scheme(
    val id: String,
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
    val eligibilityScore: Float = 0f  // computed by engine
)