package com.arogyasnidhi.app.ui.screens.documents

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class DocumentViewModel @Inject constructor() : ViewModel() {

    private val _documents = MutableStateFlow(
        listOf(
            DocumentItem("1", "Aadhaar Card", "ಆಧಾರ್ ಕಾರ್ಡ್", "12-digit unique identity number", true, true, listOf("ayushman_bharat", "pmjay")),
            DocumentItem("2", "BPL Card", "ಬಿಪಿಎಲ್ ಕಾರ್ಡ್", "Below Poverty Line ration card", true, false, listOf("ayushman_bharat")),
            DocumentItem("3", "Income Certificate", "ಆದಾಯ ಪ್ರಮಾಣಪತ್ರ", "Annual income proof from Tahsildar", true, false, listOf("karnataka_arogya")),
            DocumentItem("4", "Ration Card", "ರೇಷನ್ ಕಾರ್ಡ್", "Food security card from government", false, true, listOf("karnataka_arogya")),
            DocumentItem("5", "Caste Certificate", "ಜಾತಿ ಪ್ರಮಾಣಪತ್ರ", "SC/ST/OBC certificate if applicable", false, false, listOf()),
            DocumentItem("6", "Bank Passbook", "ಬ್ಯಾಂಕ್ ಪಾಸ್‌ಬುಕ್", "First page of bank account", false, true, listOf("pmjay"))
        )
    )
    val documents = _documents.asStateFlow()

    fun toggleDocument(docId: String) {
        _documents.update { list ->
            list.map { if (it.id == docId) it.copy(isUploaded = !it.isUploaded) else it }
        }
    }
}