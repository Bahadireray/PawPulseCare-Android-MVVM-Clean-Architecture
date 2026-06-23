package com.example.pawpulsecare.data.remote.mock

import com.example.pawpulsecare.data.remote.dto.PawPulseMockDto
import kotlinx.coroutines.delay
import javax.inject.Inject

class MockPetHealthRemoteDataSource @Inject constructor(
    private val jsonDataSource: MockJsonDataSource
) {
    suspend fun fetchAll(): PawPulseMockDto {
        delay(250)
        return jsonDataSource.load()
    }
}
