
package com.example.sporthub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sporthub.data.Athlete
import com.example.sporthub.domain.repository.AthleteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AthleteDetailViewModel(
    private val athleteId: Int,
    private val repository: AthleteRepository
) : ViewModel() {

    private val _athlete = MutableStateFlow<Athlete?>(null)
    val athlete: StateFlow<Athlete?> = _athlete

    init {
        loadAthlete()
    }

    private fun loadAthlete() {
        viewModelScope.launch {
            try {
                _athlete.value = repository.getAthletes()
                    .firstOrNull { it.id == athleteId }
            } catch (e: Exception) {
                _athlete.value = null
            }
        }
    }
}
