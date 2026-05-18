package com.arogyasnidhi.app.ui.screens.hospitals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arogyasnidhi.app.domain.model.Hospital
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HospitalViewModel @Inject constructor() : ViewModel() {

    private val allHospitals = listOf(
        Hospital("1", "Victoria Hospital", "KR Market, Bengaluru", "Bengaluru Urban", "Karnataka",
            12.9653, 77.5671, "+91-80-2670-1150", true, true, true,
            listOf("ayushman_bharat", "karnataka_arogya"), 4.2f, 1200, 2.1),
        Hospital("2", "Jayadeva Institute of Cardiology", "Jayanagar, Bengaluru", "Bengaluru Urban", "Karnataka",
            12.9197, 77.5882, "+91-80-2659-7750", true, true, false,
            listOf("pmjay"), 4.6f, 500, 5.3),
        Hospital("3", "Mysuru District Hospital", "Saraswathipuram, Mysuru", "Mysuru", "Karnataka",
            12.2958, 76.6394, "+91-821-2420-333", true, false, true,
            listOf("karnataka_arogya"), 3.8f, 800, 0.8),
        Hospital("4", "KIMS Hubli", "Vidyanagar, Hubli", "Dharwad", "Karnataka",
            15.3647, 75.1240, "+91-836-2371-000", false, true, false,
            listOf("ayushman_bharat"), 4.4f, 300, 3.2)
    )

    private val _hospitals = MutableStateFlow(allHospitals)
    val hospitals = _hospitals.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun search(query: String) {
        _hospitals.value = if (query.isBlank()) allHospitals
        else allHospitals.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.district.contains(query, ignoreCase = true) ||
                    it.address.contains(query, ignoreCase = true)
        }
    }

    fun applyFilter(filter: String) {
        _hospitals.value = when (filter) {
            "Government" -> allHospitals.filter { it.isGovernment }
            "Emergency" -> allHospitals.filter { it.isEmergency }
            "Empaneled" -> allHospitals.filter { it.isEmpaneled }
            else -> allHospitals
        }
    }
}