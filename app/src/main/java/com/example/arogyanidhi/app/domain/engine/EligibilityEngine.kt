package com.arogyasnidhi.app.domain.engine

import com.arogyasnidhi.app.domain.model.Scheme
import javax.inject.Inject
import javax.inject.Singleton

data class UserProfile(
    val annualIncomeINR: Int,
    val isAbovePovertyLine: Boolean,
    val isBPL: Boolean,
    val familySize: Int,
    val district: String,
    val state: String,
    val hasSeniorCitizen: Boolean,
    val hasDisabledMember: Boolean,
    val occupation: Occupation,
    val hasRationCard: Boolean,
    val hasAadhaar: Boolean
)

enum class Occupation {
    FARMER, DAILY_WAGE_WORKER, SMALL_BUSINESS, GOVERNMENT_EMPLOYEE,
    PRIVATE_EMPLOYEE, UNEMPLOYED, STUDENT, OTHER
}

data class EligibilityResult(
    val scheme: Scheme,
    val eligibilityScore: Float,        // 0.0 to 1.0
    val confidence: EligibilityConfidence,
    val matchedCriteria: List<String>,
    val missingCriteria: List<String>
)

enum class EligibilityConfidence {
    HIGH, MEDIUM, LOW, NOT_ELIGIBLE
}

@Singleton
class EligibilityEngine @Inject constructor() {

    fun evaluate(profile: UserProfile, schemes: List<Scheme>): List<EligibilityResult> {
        return schemes
            .map { scheme -> evaluateScheme(profile, scheme) }
            .filter { it.confidence != EligibilityConfidence.NOT_ELIGIBLE }
            .sortedByDescending { it.eligibilityScore }
    }

    private fun evaluateScheme(profile: UserProfile, scheme: Scheme): EligibilityResult {
        var score = 0f
        val matched = mutableListOf<String>()
        val missing = mutableListOf<String>()
        val rules = getRulesForScheme(scheme.id)

        rules.forEach { rule ->
            val result = rule.evaluate(profile)
            score += result.weight * result.score
            if (result.score > 0.5f) matched.add(result.label)
            else if (rule.isRequired) missing.add(result.label)
        }

        val normalized = (score / rules.sumOf { it.weight.toDouble() }).toFloat().coerceIn(0f, 1f)
        val confidence = when {
            normalized >= 0.80f -> EligibilityConfidence.HIGH
            normalized >= 0.55f -> EligibilityConfidence.MEDIUM
            normalized >= 0.30f -> EligibilityConfidence.LOW
            else -> EligibilityConfidence.NOT_ELIGIBLE
        }

        return EligibilityResult(
            scheme = scheme.copy(eligibilityScore = normalized),
            eligibilityScore = normalized,
            confidence = confidence,
            matchedCriteria = matched,
            missingCriteria = missing
        )
    }

    private fun getRulesForScheme(schemeId: String): List<EligibilityRule> {
        return when (schemeId) {
            "ayushman_bharat" -> ayushmanBharatRules()
            "karnataka_arogya" -> karnatakaArogyaRules()
            "pmjay" -> pmjayRules()
            "aam_aadmi_bima" -> aamAadmiBimaRules()
            else -> defaultHealthRules()
        }
    }

    private fun ayushmanBharatRules() = listOf(
        EligibilityRule("BPL Status", weight = 3f, isRequired = true) {
            if (it.isBPL) RuleResult(1f, "BPL Status", 3f)
            else if (!it.isAbovePovertyLine && it.annualIncomeINR < 500000) RuleResult(0.7f, "Low Income", 3f)
            else RuleResult(0f, "BPL Status", 3f)
        },
        EligibilityRule("Aadhaar Card", weight = 2f, isRequired = true) {
            if (it.hasAadhaar) RuleResult(1f, "Has Aadhaar", 2f) else RuleResult(0f, "Aadhaar Required", 2f)
        },
        EligibilityRule("Income Limit", weight = 2f, isRequired = false) {
            val score = when {
                it.annualIncomeINR < 100000 -> 1f
                it.annualIncomeINR < 300000 -> 0.8f
                it.annualIncomeINR < 500000 -> 0.5f
                else -> 0f
            }
            RuleResult(score, "Annual Income", 2f)
        },
        EligibilityRule("Occupation", weight = 1f, isRequired = false) {
            val score = when (it.occupation) {
                Occupation.FARMER, Occupation.DAILY_WAGE_WORKER -> 1f
                Occupation.SMALL_BUSINESS, Occupation.UNEMPLOYED -> 0.7f
                else -> 0.3f
            }
            RuleResult(score, "Occupation: ${it.occupation.name}", 1f)
        }
    )

    private fun karnatakaArogyaRules() = listOf(
        EligibilityRule("Karnataka Resident", weight = 3f, isRequired = true) {
            if (it.state.equals("Karnataka", ignoreCase = true)) RuleResult(1f, "Karnataka Resident", 3f)
            else RuleResult(0f, "Must be Karnataka Resident", 3f)
        },
        EligibilityRule("Ration Card", weight = 2f, isRequired = true) {
            if (it.hasRationCard) RuleResult(1f, "Has Ration Card", 2f)
            else RuleResult(0f, "Ration Card Required", 2f)
        },
        EligibilityRule("Income", weight = 2f, isRequired = false) {
            val score = if (it.annualIncomeINR < 200000) 1f else if (it.annualIncomeINR < 350000) 0.6f else 0f
            RuleResult(score, "Income Criteria", 2f)
        }
    )

    private fun pmjayRules() = ayushmanBharatRules()
    private fun aamAadmiBimaRules() = listOf(
        EligibilityRule("BPL", weight = 3f, isRequired = true) {
            if (it.isBPL) RuleResult(1f, "BPL", 3f) else RuleResult(0f, "BPL Required", 3f)
        },
        EligibilityRule("Family Head Age", weight = 1f, isRequired = false) {
            RuleResult(0.8f, "Family Head", 1f)
        }
    )
    private fun defaultHealthRules() = listOf(
        EligibilityRule("General Eligibility", weight = 1f, isRequired = false) {
            RuleResult(0.5f, "General", 1f)
        }
    )
}

data class RuleResult(val score: Float, val label: String, val weight: Float)

class EligibilityRule(
    val label: String,
    val weight: Float,
    val isRequired: Boolean,
    val evaluate: (UserProfile) -> RuleResult
)