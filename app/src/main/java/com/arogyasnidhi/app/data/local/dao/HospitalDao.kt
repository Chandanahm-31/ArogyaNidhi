package com.arogyasnidhi.app.data.local.dao

import androidx.room.*
import com.arogyasnidhi.app.data.local.entities.HospitalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HospitalDao {
    @Query("SELECT * FROM hospitals WHERE district LIKE '%' || :district || '%'")
    fun getHospitalsByDistrict(district: String): Flow<List<HospitalEntity>>

    @Query("SELECT * FROM hospitals WHERE isEmergency = 1")
    fun getEmergencyHospitals(): Flow<List<HospitalEntity>>

    @Query("SELECT * FROM hospitals WHERE isEmpaneled = 1")
    fun getEmpaneledHospitals(): Flow<List<HospitalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHospitals(hospitals: List<HospitalEntity>)

    @Query("SELECT * FROM hospitals")
    fun getAllHospitals(): Flow<List<HospitalEntity>>
}
