# Architecture Decisions

## Clean Architecture Boundaries

PawPulse Care keeps UI, domain and data responsibilities separate:

- `presentation` owns Compose, Routes, ViewModels, UiState and UiEvent.
- `domain` owns business models, repository contracts and use cases.
- `data` owns DTOs, JSON mock remote source, Room-ready local layer, mappers and repository implementation.
- `core` owns reusable primitives such as error mapping, security, notification and UI components.

## Mock First, Retrofit Ready

The app currently reads `mock_pawpulse.json` through a mock data source. Retrofit and OkHttp are still configured so the repository can be replaced with a real backend without changing presentation screens.

## Local First Direction

Room tables and a sync queue are prepared. In production, the repository should read cached Room data first, refresh remote data when online, and enqueue offline mutations.

## State and Event Contracts

Every screen has its own `UiState` and `UiEvent` types. This prevents UI logic from spreading into Composables and keeps ViewModels testable.
