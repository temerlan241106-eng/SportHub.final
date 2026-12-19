package com.example.sporthub.data.repository

import com.example.sporthub.data.Athlete
import com.example.sporthub.data.remote.SportApi
import com.example.sporthub.domain.repository.AthleteRepository



class AthleteRepositoryImpl(
    private val api: SportApi
) : AthleteRepository {

    override suspend fun getAthletes(): List<Athlete> {

        val names = listOf(
            "Cristiano Ronaldo",
            "Lionel Messi",
            "LeBron James",
            "Stephen Curry",
            "Novak Djokovic",
            "Carlos Alcaraz",
            "Max Verstappen",
            "Simone Biles",
            "Kylian Mbappe",
            "Erling Haaland"
        )

        val result = mutableListOf<Athlete>()

        for ((index, name) in names.withIndex()) {

     // r1
            val response = api.searchPlayers(name)

            val player = response.player
                ?.filterNotNull()
                ?.firstOrNull()

            if (player != null) {
                result.add(
                    Athlete(
                        id = player.idPlayer?.toIntOrNull()
                            ?: index + 1,
                        name = player.strPlayer ?: name,
                        sport = player.strSport ?: "Other",
                        country = player.strNationality ?: "Unknown",
                        description = player.strDescriptionEN
                            ?: "Professional athlete"
                    )
                )
            }
        }

        if (result.isEmpty()) {
            throw Exception("No athletes found")
        }

        return result
    }
}
