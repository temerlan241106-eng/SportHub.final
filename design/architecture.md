# SportHub — SIS4 Architecture

## 1. Screens (View)
- AthletesScreen — displays the list of athletes.
- AthleteDetailScreen — displays athlete details.
- FavoritesScreen — displays favorite athletes.

## 2. ViewModels
- AthletesViewModel — manages the athlete list, search, sport filter, and favorites.

## 3. UiState
AthletesUiState:
- athletes
- searchQuery
- selectedSport
- favoriteAthleteIds
- isLoading
- error

## 4. Events
- onSearchChange
- onSportSelected
- onFavoriteClick
- onRetry

## 5. Repository
AthleteRepository owns the athlete data and provides suspend functions with delay() and simulated errors.

## 6. Trace one click
When the user changes the search query, AthletesScreen calls onSearchChange. AthletesViewModel updates searchQuery in AthletesUiState using copy(). The screen receives the updated state and displays the filtered athletes.