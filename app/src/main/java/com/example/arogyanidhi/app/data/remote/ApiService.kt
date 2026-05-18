package com.arogyasnidhi.app.data.remote

import retrofit2.http.*

interface ApiService {
    @GET("schemes")
    suspend fun getSchemes(): List<SchemeResponse>

    @GET("hospitals")
    suspend fun getHospitals(@Query("district") district: String): List<HospitalResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse
}

data class LoginRequest(val email: String, val password: String)
data class RegisterRequest(val username: String, val email: String, val password: String)
data class AuthResponse(val token: String, val userId: String, val name: String)
data class SchemeResponse(val id: String, val name: String, val description: String, val maxCoverage: Double)
data class HospitalResponse(val id: String, val name: String, val address: String, val lat: Double, val lng: Double)