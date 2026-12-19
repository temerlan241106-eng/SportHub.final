# SportHub — Android Application Architecture

## 1. Application Overview

SportHub is an Android application developed using Kotlin and Jetpack Compose. It allows users to explore professional athletes, view athlete information, manage favorites, and use a custom workout timer.

## 2. Screens (View)

- **LoginScreen** — user login.
- **RegisterScreen** — user registration.
- **AthletesScreen** — displays athletes with search and sport filters.
- **AthleteDetailScreen** — displays detailed athlete information.
- **FavoritesScreen** — displays favorite athletes.
- **WorkoutTimerScreen** — provides workout types, custom duration, and timer controls.

## 3. ViewModels

- **AuthViewModel** — manages registration, login, and logout.
- **AthletesViewModel** — manages athlete loading, search, sport filtering, and favorites.
- **AthleteDetailViewModel** — manages athlete details.

## 4. Data Layer

- **AthleteRepositoryImpl** — retrieves athlete information from the remote API.
- **AuthRepositoryImpl** — handles Firebase Authentication.
- **FirestoreRepository** — saves and retrieves user data.
- **SportApi** — Retrofit interface for TheSportsDB API.

## 5. UI State Management

StateFlow is used to manage reactive UI state.

**AthletesUiState includes:**
- athletes
- searchQuery
- selectedSport
- favoriteAthleteIds
- isLoading
- error

## 6. External Services

- Firebase Authentication — user registration and login.
- Cloud Firestore — user data storage.
- Firebase Analytics — application event tracking.
- TheSportsDB API — athlete information.

## 7. Architecture Pattern

The application uses MVVM (Model-View-ViewModel) and the Repository Pattern.

Koin is used for dependency injection. Kotlin Coroutines and Flow handle asynchronous operations and reactive state updates.

## 8. Technologies

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- Repository Pattern
- Koin
- Firebase
- Retrofit
- Kotlin Coroutines
- StateFlow
- Navigation Compose
