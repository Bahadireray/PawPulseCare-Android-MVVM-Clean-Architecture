package com.example.pawpulsecare.presentation.auth

import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.security.SecureSessionStorage
import com.example.pawpulsecare.core.ui.UiText
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val secureSessionStorage: SecureSessionStorage
) : BaseViewModel<LoginUiState, LoginUiEvent>(LoginUiState()) {
    override fun onEvent(event: LoginUiEvent) {
        when (event) {
            LoginUiEvent.ContinueClicked -> secureSessionStorage.saveSelectedPetId("PET-001")
            LoginUiEvent.BiometricClicked -> showMessage(UiText.Resource(R.string.secure_session))
        }
    }
}
