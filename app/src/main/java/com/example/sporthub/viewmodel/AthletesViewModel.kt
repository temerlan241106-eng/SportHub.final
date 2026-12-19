
package com.example.sporthub.viewmodel

import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sporthub.data.Athlete
import com.example.sporthub.domain.repository.AthleteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AthletesViewModel(
    private val repository: AthleteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AthletesUiState())
    val uiState: StateFlow<AthletesUiState> = _uiState.asStateFlow()

    private var allAthletes: List<Athlete> = emptyList()

    init {
        loadAthletes()
    }

    fun loadAthletes() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            try {
                allAthletes = repository.getAthletes()

                _uiState.value = _uiState.value.copy(
                    isLoading = false
                )

                updateFilteredAthletes()

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load athletes"
                )
            }
        }
    }

    fun onSearchChange(query: String) {
        _uiState.value = _uiState.value.copy(
            searchQuery = query
        )
        updateFilteredAthletes()
    }

    fun onSportSelected(sport: String?) {
        _uiState.value = _uiState.value.copy(
            selectedSport = sport
        )
        updateFilteredAthletes()
    }

    fun onFavoriteClick(athleteId: Int) {
        val current = _uiState.value.favoriteAthleteIds

        val updated = if (athleteId in current) {
            current - athleteId
        } else {
            current + athleteId
        }

        _uiState.value = _uiState.value.copy(
            favoriteAthleteIds = updated
        )
    }

    fun onRetry() {
        loadAthletes()
    }

    private fun updateFilteredAthletes() {
        val state = _uiState.value

        val filtered = allAthletes.filter { athlete ->
            val matchesQuery = athlete.name.contains(
                state.searchQuery,
                ignoreCase = true
            )

            val matchesSport =
                state.selectedSport == null ||
                        athlete.sport == state.selectedSport

            matchesQuery && matchesSport
        }

        _uiState.value = state.copy(
            athletes = filtered
        )
    }
}
