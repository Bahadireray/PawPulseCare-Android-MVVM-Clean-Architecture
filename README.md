# PawPulse Care

**PawPulse Care** is a professional Android case project for pet health tracking. It is designed around a real product scenario: pet owners need one calm, reliable, offline-friendly place to manage pet profiles, vaccine schedules, veterinary appointments, food and medicine reminders, health history, weight tracking, emergency veterinary access, and synchronization status.

The project was built as a Clean Architecture style Android application using **Kotlin**, **Jetpack Compose**, **Material 3**, **MVVM**, **Hilt**, **KSP**, **StateFlow**, **Navigation Compose**, **Room-ready local storage**, **WorkManager-ready local reminders**, **Gson-based mock JSON**, and a **Retrofit-ready network layer**.

---

## 1. Product Summary

PawPulse Care helps pet owners track the health and daily care needs of one or multiple pets. The application focuses on these real-life problems:

- vaccine dates can be forgotten,
- veterinary appointments can be missed,
- food and medication routines can be hard to follow,
- health records are often scattered across notes, photos, and memory,
- multiple pets make tracking more complex,
- emergency veterinary information must be accessible quickly,
- critical records should still be available without internet.

The case is intentionally more than a simple CRUD app. It demonstrates modular state management, localized resources, permission handling, local-first architecture planning, mock remote data, Room-ready persistence, local notifications, and offline sync simulation.

---

## 2. App Name Decision

The chosen application name is **PawPulse Care**.

Why this name works:

- **Paw** clearly signals pets.
- **Pulse** suggests health monitoring and regular tracking.
- **Care** makes the product friendly, trustworthy, and user-oriented.
- The name is short, English, memorable, and suitable for a portfolio case.

---

## 3. Implemented Screens

The current case implementation includes the following Compose screens:

1. **Login / Entry**
   - Pet owner entry
   - Secure session message
   - Biometric-ready action

2. **Permission Gate**
   - Notification permission rationale
   - Location permission rationale
   - Camera permission rationale
   - Continues even if the user skips permissions

3. **Home Dashboard**
   - Pet selector
   - Upcoming vaccines
   - Upcoming veterinary appointments
   - Food and medicine reminders
   - Quick actions
   - Weight chart preview
   - Care insight card
   - Offline sync waiting card

4. **Pet Profile**
   - Breed, age, weight
   - Microchip number
   - Allergies
   - Owner and primary vet details
   - Pet Passport navigation

5. **Vaccine Schedule**
   - Planned, upcoming, overdue, and completed vaccines
   - Status chips
   - Mark-completed action simulation

6. **Calendar / Appointments**
   - Monthly calendar mock layout
   - Appointment, vaccine, food, and medicine event list

7. **Reminders**
   - Food reminders
   - Medicine reminders
   - Active/passive switch interaction

8. **Health History**
   - Timeline-style health records
   - Veterinary checks
   - Vaccine records
   - Allergy notes

9. **Weight Tracking**
   - Current weight
   - Target weight
   - Lightweight Compose chart
   - Weight record list

10. **Emergency Vet**
    - Emergency clinic cards
    - Open/closed state
    - Distance
    - Call and route actions

11. **Pet Passport**
    - Extra case module
    - Emergency share card
    - Microchip, allergy, and vet information
    - Mock QR visual

12. **Sync Center**
    - Room-ready local storage indicator
    - WorkManager reminder scheduling indicator
    - Mock JSON remote indicator
    - Pending and failed sync records
    - Retry simulation

---

## 4. Architecture

The project follows Clean Architecture style boundaries with a pragmatic single-module Android case structure.

```text
app/             Application, Activity, Navigation
di/              Hilt modules
core/            Error handling, UI primitives, security, permissions, notification utilities
domain/          Models, repository interfaces, use cases
data/            DTOs, mock service, mappers, repository implementation, Room-ready local layer
presentation/    Route, ViewModel, UiState, UiEvent, Compose screens
```

### Package Structure

```text
com.example.pawpulsecare
 ├── app
 │   ├── MainActivity.kt
 │   ├── PawPulseApplication.kt
 │   └── navigation
 │       ├── Routes.kt
 │       └── PawPulseNavGraph.kt
 ├── di
 │   ├── NetworkModule.kt
 │   └── RepositoryModule.kt
 ├── core
 │   ├── base
 │   ├── error
 │   ├── notification
 │   ├── security
 │   └── ui
 ├── domain
 │   ├── model
 │   ├── repository
 │   └── usecase
 ├── data
 │   ├── local
 │   ├── mapper
 │   ├── remote
 │   └── repository
 └── presentation
     ├── auth
     ├── permissions
     ├── home
     ├── profile
     ├── vaccine
     ├── calendar
     ├── reminder
     ├── health
     ├── weight
     ├── emergency
     ├── passport
     └── sync
```

---

## 5. Technology Stack

| Area | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Design System | Material 3 |
| Architecture | MVVM + Clean Architecture style boundaries |
| Dependency Injection | Hilt |
| Annotation Processing | KSP |
| State Management | StateFlow |
| Lifecycle Collection | `collectAsStateWithLifecycle` |
| Navigation | Navigation Compose |
| State Restoration | `SavedStateHandle` for route arguments |
| Mock Data | JSON asset + Gson |
| Network Ready Layer | Retrofit + OkHttp + Gson converter |
| Local Storage Ready | Room |
| Background Work Ready | WorkManager |
| Reminder Ready Layer | Local notification worker skeleton |
| Secure Storage | AndroidX Security Crypto |
| Keystore | Android Keystore |
| Biometric | BiometricPrompt with BIOMETRIC_STRONG and CryptoObject-ready manager |
| Logging | Timber |

---

## 6. Version Set

The project uses a modern Android version setup suitable for a portfolio case:

```toml
AGP                = 8.7.0
Kotlin             = 2.0.21
KSP                = 2.0.21-1.0.28
Compose BOM        = 2025.02.00
compileSdk         = 35
targetSdk          = 35
minSdk             = 24
Hilt               = 2.51.1
Navigation Compose = 2.8.4
Retrofit           = 2.11.0
OkHttp             = 4.12.0
Gson               = 2.11.0
Room               = 2.6.1
WorkManager        = 2.9.1
Timber             = 5.0.1
Security Crypto    = 1.1.0
Biometric          = 1.1.0
```

---

## 7. Localization

All static UI text is managed through Android string resources.

English:

```text
app/src/main/res/values/strings.xml
```

Turkish:

```text
app/src/main/res/values-tr/strings.xml
```

This keeps the UI language-ready and prevents hardcoded static text inside Compose screens. Dynamic values such as pet names, clinic names, appointment times, and mock record descriptions come from the JSON data source.

---

## 8. UiState / UiEvent Pattern

Each feature screen owns a contract-style state and event definition.

Example:

```kotlin
data class VaccineUiState(
    val isLoading: Boolean = true,
    val vaccines: List<Vaccine> = emptyList()
) : UiState

sealed interface VaccineUiEvent : UiEvent {
    data class MarkCompleted(val vaccineId: String) : VaccineUiEvent
    data object Refresh : VaccineUiEvent
}
```

This keeps screen behavior predictable:

```text
User Action
   ↓
UiEvent
   ↓
ViewModel
   ↓
UseCase
   ↓
Repository
   ↓
UiState update
   ↓
Compose recomposition
```

---

## 9. Error Handling

The project includes a shared error mapping pipeline:

```text
Throwable
   ↓
AppError
   ↓
UiText
   ↓
Snackbar / Error UI
```

Relevant files:

```text
core/error/AppError.kt
core/error/ErrorMapper.kt
core/ui/UiText.kt
core/ui/CollectUiMessages.kt
```

The goal is to prevent every screen from writing its own error mapping logic.

---

## 10. Data Layer

The app currently uses a JSON-backed mock remote data source.

```text
app/src/main/assets/mock_pawpulse.json
```

Data flow:

```text
mock_pawpulse.json
   ↓
MockJsonDataSource
   ↓
MockPetHealthRemoteDataSource
   ↓
DTO models
   ↓
Mapper functions
   ↓
Domain models
   ↓
Repository implementation
   ↓
Use cases
   ↓
ViewModels
   ↓
Compose UI
```

This makes the app easy to replace with a real backend later. The Retrofit interface is already placed under:

```text
data/remote/api/PawPulseApi.kt
```

---

## 11. Network Layer

The Hilt `NetworkModule` provides:

- `Gson`
- `OkHttpClient`
- `Retrofit`
- request timeout configuration
- debug-only basic HTTP logging
- `PawPulseApi`

The current UI uses the mock data source, but the network layer is intentionally ready for a future API-backed implementation.

---

## 12. Room and Local-First Plan

Room entities and DAO are included to show the local-first persistence strategy.

Included local tables:

- `pets`
- `vaccines`
- `appointments`
- `reminders`
- `health_records`
- `weight_records`
- `sync_queue`

Relevant files:

```text
data/local/entity/Entities.kt
data/local/dao/PawPulseDao.kt
data/local/database/PawPulseDatabase.kt
```

The case can evolve into a true offline-first implementation by changing the repository to read from Room first, refresh from remote, and write pending changes into the sync queue.

---

## 13. Permissions

The permission gate explains why each permission is needed:

- **Notifications:** vaccine, appointment, food and medicine reminders.
- **Location:** emergency vet routes and nearby clinic actions.
- **Camera:** pet gallery and health record attachments.

The screen does not block the whole app forever. The user can continue manually, which is a better UX for a portfolio case.

---

## 14. Security

Security-related implementation is prepared in the `core/security` package.

Included:

- AndroidX Security Crypto for encrypted preferences.
- Android Keystore-backed master key.
- BiometricPrompt-ready crypto manager.
- `BIOMETRIC_STRONG` authenticator configuration.
- CryptoObject creation for biometric-based secure operations.

This is intentionally more advanced than a normal mock app because health and identity-like pet data can still be sensitive to users.

---

## 15. Extra Module Added: Pet Passport

Beyond the provided case flow, this project adds **Pet Passport** as an extra module.

Purpose:

- show microchip number,
- list allergies,
- show primary veterinarian,
- provide an emergency-ready share card,
- demonstrate how QR-based profile sharing could be added later.

This is a realistic extension for pet health applications because emergency responders, shelters, family members, or veterinarians may need quick access to core pet data.

---

## 16. How to Run

1. Open the project with Android Studio.
2. Use JDK 17.
3. Let Gradle Sync finish.
4. Run the `app` configuration on an emulator or physical Android device.

Recommended Android Studio setup:

- Android Studio Ladybug or newer
- JDK 17
- Android Gradle Plugin 8.7.0 compatible environment

---

## 17. Important Note

This ZIP was generated in a constrained environment without Android SDK execution. The project structure, dependencies, source files, resources, mock JSON, and documentation were prepared for Android Studio. Gradle sync/build should be performed locally in Android Studio.

---

## 18. Future Improvements

Good next steps for a production version:

- real Room-backed repository implementation,
- cloud sync and conflict resolution,
- local notification scheduling per reminder record,
- image picker and camera integration,
- pet gallery upload flow,
- nearby vets with Google Maps or OpenStreetMap,
- family sharing,
- PDF pet health report export,
- QR-based pet profile sharing,
- weight trend alerts,
- tablet master-detail layout,
- unit tests for use cases and ViewModels,
- Compose UI tests for critical flows.
