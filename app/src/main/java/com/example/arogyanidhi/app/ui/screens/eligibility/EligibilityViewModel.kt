package com.arogyasnidhi.app.ui.screens.eligibility

import androidx.lifecycle.ViewModel
import com.arogyasnidhi.app.domain.engine.EligibilityEngine
import com.arogyasnidhi.app.domain.engine.EligibilityResult
import com.arogyasnidhi.app.domain.engine.Occupation
import com.arogyasnidhi.app.domain.engine.UserProfile
import com.arogyasnidhi.app.domain.model.Scheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class EligibilityViewModel @Inject constructor(
    private val engine: EligibilityEngine
) : ViewModel() {

    private val _results = MutableStateFlow<List<EligibilityResult>>(emptyList())
    val results = _results.asStateFlow()

    fun submitAnswers(answers: Map<String, String>) {
        val profile = mapAnswersToProfile(answers)
        val schemes = getSampleSchemes()
        _results.value = engine.evaluate(profile, schemes)
    }

    private fun mapAnswersToProfile(answers: Map<String, String>): UserProfile {
        val income = when (answers["income"]) {
            "Below ₹1 Lakh" -> 80000
            "₹1–3 Lakhs" -> 200000
            "₹3–5 Lakhs" -> 400000
            else -> 700000
        }
        val isBPL = answers["bpl"]?.contains("BPL") == true
        val familySize = when (answers["family"]) {
            "1–2 members" -> 2; "3–4 members" -> 4; "5–6 members" -> 6; else -> 8
        }
        val occupation = when (answers["occupation"]) {
            "Farmer" -> Occupation.FARMER
            "Daily wage worker" -> Occupation.DAILY_WAGE_WORKER
            "Small business" -> Occupation.SMALL_BUSINESS
            else -> Occupation.PRIVATE_EMPLOYEE
        }
        return UserProfile(
            annualIncomeINR = income,
            isAbovePovertyLine = !isBPL,
            isBPL = isBPL,
            familySize = familySize,
            district = answers["district"] ?: "Bengaluru Urban",
            state = "Karnataka",
            hasSeniorCitizen = answers["senior"] == "Yes",
            hasDisabledMember = false,
            occupation = occupation,
            hasRationCard = answers["bpl"]?.contains("Ration") == true || isBPL,
            hasAadhaar = true
        )
    }

    private fun getSampleSchemes() = listOf(
        Scheme("ayushman_bharat", "Ayushman Bharat PM-JAY", "ಆಯುಷ್ಮಾನ್ ಭಾರತ್",
            "Health coverage up to ₹5 Lakh per family per year for secondary and tertiary hospitalization",
            "ಪ್ರತಿ ಕುಟುಂಬಕ್ಕೆ ವಾರ್ಷಿಕ ₹5 ಲಕ್ಷ ಆರೋಗ್ಯ ರಕ್ಷಣೆ",
            500000.0, listOf("BPL family", "Aadhaar required"), listOf("Aadhaar", "BPL card"),
            listOf("BPL families", "Rural poor"), "Ministry of Health", "pmjay.gov.in"),
        Scheme("karnataka_arogya", "Karnataka Arogya Karnataka", "ಕರ್ನಾಟಕ ಆರೋಗ್ಯ",
            "State-level health scheme covering up to ₹1.5 Lakh for Karnataka residents",
            "ಕರ್ನಾಟಕ ನಿವಾಸಿಗಳಿಗೆ ₹1.5 ಲಕ್ಷ ಆರೋಗ್ಯ ರಕ್ಷಣೆ",
            150000.0, listOf("Karnataka resident", "Ration card"), listOf("Aadhaar", "Ration card"),
            listOf("All Karnataka families"), "Karnataka Govt", "arogya.karnataka.gov.in"),
        Scheme("pmjay", "PM Jan Arogya Yojana", "ಪ್ರಧಾನ ಮಂತ್ರಿ ಜನ ಆರೋಗ್ಯ ಯೋಜನೆ",
            "Extended coverage for economically weaker sections",
            "ಆರ್ಥಿಕವಾಗಿ ದುರ್ಬಲ ವರ್ಗಗಳಿಗೆ ವಿಸ್ತೃತ ರಕ್ಷಣೆ",
            500000.0, listOf("Low income", "Aadhaar"), listOf("Aadhaar", "Income certificate"),
            listOf("Economically weaker sections"), "Ministry of Health", "pmjay.gov.in")
    )
}