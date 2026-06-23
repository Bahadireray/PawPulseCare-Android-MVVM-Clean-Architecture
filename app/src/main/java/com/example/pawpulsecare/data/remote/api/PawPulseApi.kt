package com.example.pawpulsecare.data.remote.api

import com.example.pawpulsecare.data.remote.dto.EmergencyVetDto
import com.example.pawpulsecare.data.remote.dto.HealthRecordDto
import com.example.pawpulsecare.data.remote.dto.PetDto
import com.example.pawpulsecare.data.remote.dto.VaccineDto
import retrofit2.http.GET
import retrofit2.http.Path

interface PawPulseApi {
    @GET("pets")
    suspend fun getPets(): List<PetDto>

    @GET("pets/{petId}/vaccines")
    suspend fun getVaccines(@Path("petId") petId: String): List<VaccineDto>

    @GET("pets/{petId}/health-records")
    suspend fun getHealthHistory(@Path("petId") petId: String): List<HealthRecordDto>

    @GET("emergency-vets")
    suspend fun getEmergencyVets(): List<EmergencyVetDto>
}
