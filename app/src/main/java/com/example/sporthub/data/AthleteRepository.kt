package com.example.sporthub.domain.repository

import com.example.sporthub.data.Athlete

interface AthleteRepository {

    suspend fun getAthletes(): List<Athlete>

}