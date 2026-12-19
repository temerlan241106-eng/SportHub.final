package com.example.sporthub.data.remote

data class AthleteResponse(
    val player: List<AthleteDto?>?
)

data class AthleteDto(
    val idPlayer: String?,
    val strPlayer: String?,
    val strSport: String?,
    val strNationality: String?,
    val strDescriptionEN: String?
)