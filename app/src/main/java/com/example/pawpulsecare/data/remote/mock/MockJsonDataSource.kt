package com.example.pawpulsecare.data.remote.mock

import android.content.Context
import com.example.pawpulsecare.data.remote.dto.PawPulseMockDto
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockJsonDataSource @Inject constructor(
    @ApplicationContext private val context: Context,
    private val gson: Gson
) {
    private var cached: PawPulseMockDto? = null

    fun load(): PawPulseMockDto {
        cached?.let { return it }
        val json = context.assets.open("mock_pawpulse.json").bufferedReader().use { it.readText() }
        return gson.fromJson(json, PawPulseMockDto::class.java).also { cached = it }
    }
}
