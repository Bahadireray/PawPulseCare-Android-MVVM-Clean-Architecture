package com.example.pawpulsecare.core.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureSessionStorage @Inject constructor(
    @ApplicationContext context: Context
) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val preferences = EncryptedSharedPreferences.create(
        context,
        "pawpulse_secure_session",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveSelectedPetId(petId: String) {
        preferences.edit().putString(KEY_SELECTED_PET_ID, petId).apply()
    }

    fun getSelectedPetId(): String? = preferences.getString(KEY_SELECTED_PET_ID, null)

    fun clear() = preferences.edit().clear().apply()

    private companion object {
        const val KEY_SELECTED_PET_ID = "selected_pet_id"
    }
}
