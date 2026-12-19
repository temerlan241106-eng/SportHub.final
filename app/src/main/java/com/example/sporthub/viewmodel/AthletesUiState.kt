package com.example.sporthub.viewmodel

import com.example.sporthub.data.Athlete

data class AthletesUiState(
    val athletes: List<Athlete> = emptyList(),
    val searchQuery: String = "",
    val selectedSport: String? = null,
    val favoriteAthleteIds: Set<Int> = emptySet(),
    val isLoading: Boolean = false,
    val error: String? = null
)